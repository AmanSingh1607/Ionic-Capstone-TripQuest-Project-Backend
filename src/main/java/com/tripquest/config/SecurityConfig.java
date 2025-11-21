package com.tripquest.config;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Arrays;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.tripquest.enums.RoleName;
import com.tripquest.security.JwtAuthenticationFilter;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {


	private final JwtAuthenticationFilter jwtAuthenticationFilter;
	private final UserDetailsService userDetailsService;

	private static final String[] SWAGGER_WHITELIST = {
			"/v3/api-docs/**",
			"/swagger-ui/**",
			"/swagger-ui.html"
	};

	@Bean
	public static PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
		return configuration.getAuthenticationManager();
	}
	
	@Bean
	CorsConfigurationSource corsConfigurationSource() {
		CorsConfiguration configuration = new CorsConfiguration();
		configuration.addAllowedOriginPattern("*");
		configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
		configuration.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type"));
		configuration.setAllowCredentials(true);
		
		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", configuration);
		return source;
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.cors(Customizer.withDefaults());
		
		http.csrf(csrf -> csrf.disable())
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.exceptionHandling(exceptions -> exceptions
						.authenticationEntryPoint(authenticationEntryPoint())
						.accessDeniedHandler(accessDeniedHandler())
				)
				.authorizeHttpRequests(authorize -> authorize
						.requestMatchers("/api/auth/**").permitAll()
						.requestMatchers(SWAGGER_WHITELIST).permitAll()
						
						.requestMatchers(HttpMethod.GET, "/api/feed/**").permitAll()
						.requestMatchers(HttpMethod.GET, "/api/destinations/**").permitAll()

						// 2. THIS LINE IS NOW CORRECT
						.requestMatchers("/api/trips/**").hasRole(RoleName.ROLE_USER.name().replace("ROLE_", ""))
						.requestMatchers("/api/dashboard/user").hasRole(RoleName.ROLE_USER.name().replace("ROLE_", ""))
						
						.requestMatchers("/api/profile/**").hasAnyRole(RoleName.ROLE_USER.name().replace("ROLE_", ""), RoleName.ROLE_ADMIN.name().replace("ROLE_", ""))
						
						// 3. THESE LINES ARE NOW CORRECT
						.requestMatchers("/api/admin/**").hasRole(RoleName.ROLE_ADMIN.name().replace("ROLE_", ""))
						.requestMatchers("/api/dashboard/admin").hasRole(RoleName.ROLE_ADMIN.name().replace("ROLE_", ""))
						.requestMatchers(HttpMethod.POST, "/api/destinations/**").hasRole(RoleName.ROLE_ADMIN.name().replace("ROLE_", ""))
						.requestMatchers(HttpMethod.PUT, "/api/destinations/**").hasRole(RoleName.ROLE_ADMIN.name().replace("ROLE_", ""))
						.requestMatchers(HttpMethod.DELETE, "/api/destinations/**").hasRole(RoleName.ROLE_ADMIN.name().replace("ROLE_", ""))
						
						.anyRequest().authenticated()
				);

		http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}
	
	@Bean
	AuthenticationEntryPoint authenticationEntryPoint() {
		return (request, response, authException) -> writeJsonError(response, HttpServletResponse.SC_UNAUTHORIZED,
				"UNAUTHORIZED", "Authentication is required or the token is invalid.", request);
	}

	@Bean
	AccessDeniedHandler accessDeniedHandler() {
		return (request, response, accessDeniedException) -> writeJsonError(response, HttpServletResponse.SC_FORBIDDEN,
				"FORBIDDEN", "You do not have permission to access this resource.", request);
	}

	private void writeJsonError(HttpServletResponse response, int status, String code, String message,
			HttpServletRequest request) throws IOException {
		response.setStatus(status);
		response.setCharacterEncoding(StandardCharsets.UTF_8.name());
		response.setContentType("application/json");
		String json = """
				{
				  "timestamp": "%s",
				  "status": %d,
				  "error": "%s",
				  "message": "%s",
				  "path": "%s"
				}
				""".formatted(Instant.now().toString(), status, code, escape(message), request.getRequestURI());
		response.getWriter().write(json);
	}

	private String escape(String s) {
		if (s == null)
			return "";
		return s.replace("\\", "\\\\").replace("\"", "\\\"");
	}
}