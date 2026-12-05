
package uts.edu.java.corte3.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import uts.edu.java.corte3.modelo.Usuario;
import uts.edu.java.corte3.repositorio.UsuarioRepositorio;
import uts.edu.java.corte3.seguridad.ActualizarClaveUsuario;
import uts.edu.java.corte3.seguridad.PasswordEncoderCompatibilidad;

@Configuration
public class SeguridadConfig {

    @Bean
    public PasswordEncoder passwordEncoder(
            PasswordEncoderCompatibilidad passwordEncoderCompatibilidad) {
        return passwordEncoderCompatibilidad;
    }

    @Bean
    public UserDetailsService userDetailsService(
            UsuarioRepositorio usuarioRepositorio) {

        return nombreUsuario -> {
            Usuario usuario = usuarioRepositorio
                    .findByNombreUsuario(nombreUsuario);

            if (usuario == null) {
                throw new UsernameNotFoundException(
                        "Usuario no encontrado.");
            }

            String tipo = usuario.getTipoUsuario();

            if (!"Administrador".equalsIgnoreCase(tipo)
                    && !"Vendedor".equalsIgnoreCase(tipo)) {
                throw new UsernameNotFoundException(
                        "Tipo de usuario no autorizado.");
            }

            String rol = "ROLE_" + tipo.trim().toUpperCase();

            return User.withUsername(usuario.getNombreUsuario())
                    .password(usuario.getClave())
                    .authorities(rol)
                    .build();
        };
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider(
            UserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder,
            ActualizarClaveUsuario actualizarClaveUsuario) {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(userDetailsService);

        provider.setPasswordEncoder(passwordEncoder);
        provider.setUserDetailsPasswordService(actualizarClaveUsuario);

        return provider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            DaoAuthenticationProvider authenticationProvider)
            throws Exception {

        http
            .authenticationProvider(authenticationProvider)

            .authorizeHttpRequests(auth -> auth

                .requestMatchers(
                    "/",
                    "/login",
                    "/css/**",
                    "/js/**",
                    "/img/**",
                    "/webjars/**"
                ).permitAll()

                .requestMatchers("/usuarios/cambiar-clave")
                    .hasAnyRole("ADMINISTRADOR", "VENDEDOR")

                .requestMatchers("/usuarios/**")
                    .hasRole("ADMINISTRADOR")

                .requestMatchers(
                    "/proveedores/**",
                    "/reportes/**"
                ).hasRole("ADMINISTRADOR")

                .requestMatchers(
                    "/productos/nuevo",
                    "/productos/guardar",
                    "/productos/editar/**",
                    "/productos/eliminar/**",
                    "/clientes/editar/**",
                    "/clientes/eliminar/**"
                ).hasRole("ADMINISTRADOR")

                .anyRequest().authenticated()
            )

            .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .usernameParameter("username")
                .passwordParameter("password")
                .defaultSuccessUrl("/home", true)
                .failureUrl("/login?error=true")
                .permitAll()
            )

            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout=true")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .permitAll()
            );

        return http.build();
    }
}
