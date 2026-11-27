package cl.duoc.automotora.security;
import jakarta.servlet.http.HttpServletResponse; import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*; import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager; import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity; import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy; import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.*; import java.util.*;
@Configuration @EnableWebSecurity @EnableMethodSecurity
public class SecurityConfig {
    private final JwtAuthenticationFilter filter;
    @Value("${app.cors.allowed-origins:http://localhost:5173}") private String origins;
    public SecurityConfig(JwtAuthenticationFilter filter) { this.filter = filter; }
    @Bean public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.cors(c -> c.configurationSource(cors())).csrf(c -> c.disable()).headers(h -> h.frameOptions(f -> f.sameOrigin()))
            .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .exceptionHandling(e -> e
                .authenticationEntryPoint((rq, rs, ex) -> { rs.setStatus(401); rs.setContentType("application/json"); rs.getWriter().write("{\"status\":401,\"mensaje\":\"Token ausente o inválido.\"}"); })
                .accessDeniedHandler((rq, rs, ex) -> { rs.setStatus(403); rs.setContentType("application/json"); rs.getWriter().write("{\"status\":403,\"mensaje\":\"Acceso denegado.\"}"); }))
            .authorizeHttpRequests(a -> a
                .requestMatchers("/api/v1/auth/**", "/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**", "/h2-console/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/v1/productos", "/api/v1/productos/**", "/api/v1/categorias", "/api/v1/categorias/**").permitAll()
                .requestMatchers("/api/v1/productos", "/api/v1/productos/**", "/api/v1/categorias", "/api/v1/categorias/**").hasRole("ADMINISTRADOR")
                .requestMatchers("/api/v1/usuarios/me").authenticated()
                .requestMatchers("/api/v1/usuarios", "/api/v1/usuarios/**").hasRole("ADMINISTRADOR")
                .requestMatchers(HttpMethod.POST, "/api/v1/boletas").hasAnyRole("CLIENTE", "ADMINISTRADOR")
                .requestMatchers(HttpMethod.GET, "/api/v1/boletas", "/api/v1/boletas/**").hasAnyRole("ADMINISTRADOR", "VENDEDOR", "CLIENTE")
                .requestMatchers(HttpMethod.PATCH, "/api/v1/boletas/**").hasRole("ADMINISTRADOR")
                .anyRequest().hasRole("ADMINISTRADOR"))
            .addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
    @Bean public CorsConfigurationSource cors() {
        CorsConfiguration c = new CorsConfiguration();
        c.setAllowedOrigins(Arrays.stream(origins.split(",")).map(String::trim).toList());
        c.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        c.setAllowedHeaders(List.of("Authorization", "Content-Type")); c.setAllowCredentials(true);
        UrlBasedCorsConfigurationSource s = new UrlBasedCorsConfigurationSource(); s.registerCorsConfiguration("/**", c); return s;
    }
    @Bean public PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }
    @Bean public AuthenticationManager authManager(AuthenticationConfiguration c) throws Exception { return c.getAuthenticationManager(); }
}