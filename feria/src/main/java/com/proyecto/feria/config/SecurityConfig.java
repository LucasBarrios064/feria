package com.proyecto.feria.config;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        // Solo para desarrollo (acepta contraseñas sin encriptar)
        return NoOpPasswordEncoder.getInstance();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Desactiva protección CSRF (solo en desarrollo)
                .authorizeHttpRequests(auth -> auth
                        // Permitir acceso a login y recursos estáticos
                        .requestMatchers("/login", "/css/**", "/js/**", "/images/**").permitAll()
                        .anyRequest().permitAll())
                // Desactivar el formulario de login automático de Spring
                .formLogin(form -> form.disable())
                // Configurar logout
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                        .permitAll());

        return http.build();
    }

    @Bean
    public FilterRegistrationBean<SesionFilter> sessionFilterRegistration(SesionFilter filter) {

        FilterRegistrationBean<SesionFilter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(filter);
        registrationBean.addUrlPatterns("/*"); // se aplica a todas las rutas
        registrationBean.setOrder(1); // prioridad del filtro
        return registrationBean;
    }

}
