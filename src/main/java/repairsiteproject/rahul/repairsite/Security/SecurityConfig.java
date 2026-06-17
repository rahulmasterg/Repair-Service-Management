package repairsiteproject.rahul.repairsite.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

        @Bean
        public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

            http
                // Disable CSRF (for APIs + simplicity)
                .csrf(csrf -> csrf.disable())

                // Enable CORS
                .cors(cors -> {})

                // Authorization Rules
                .authorizeHttpRequests(auth -> auth

                    // ===============================
                    // PUBLIC ROUTES (NO LOGIN)
                    // ===============================
                    .requestMatchers(
                            "/admin/login",
                            "/admin/register",
                            "/admin/logout",

                            "/api/admins/login",
                            "/api/admins/register",

                            "/api/feedbacks/**",
                            "/api/enquiries/**",
                            "/api/services/**",
                            "/api/products/**",
                            "/api/courses/**",
                            "/api/tutorials/**",

                            "/css/**",
                            "/js/**",
                            "/images/**",
                            "/*"
                    ).permitAll()

                    .requestMatchers("/store", "/store/**").permitAll()
                    .requestMatchers("/services", "/services/**").permitAll()

                    // ===============================
                    // ADMIN PROTECTED ROUTES
                    // ===============================
                    .requestMatchers("/admin/dashboard").hasRole("MAIN_ADMIN")

                    // (Optional: if role-based)
                    // .requestMatchers("/admin/**").hasRole("ADMIN")

                    // ===============================
                    // ALL OTHER REQUESTS
                    // ===============================
                    .anyRequest().authenticated()
                )

                // Disable default login (we use custom Thymeleaf login)
                .formLogin(form -> form.disable())

                // Disable HTTP Basic
                .httpBasic(httpBasic -> httpBasic.disable());

            return http.build();
        }

        // SINGLE PASSWORD ENCODER (ONLY HERE)
        @Bean
        public PasswordEncoder passwordEncoder() {
            return new BCryptPasswordEncoder();
        }

        // Needed for login/JWT (future use)
        @Bean
        public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
            return config.getAuthenticationManager();
        }
}