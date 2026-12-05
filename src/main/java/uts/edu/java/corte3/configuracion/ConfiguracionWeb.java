package uts.edu.java.corte3.configuracion;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import uts.edu.java.corte3.seguridad.SeguridadInterceptor;

@Configuration
public class ConfiguracionWeb implements WebMvcConfigurer {

    @Autowired
    private SeguridadInterceptor seguridadInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        registry.addInterceptor(seguridadInterceptor)
                .addPathPatterns(
                        "/home",
                        "/clientes/**",
                        "/proveedores/**",
                        "/productos/**",
                        "/usuarios/**",
                        "/ventas/**",
                        "/detalleventas/**",
                        "/reportes/**"
                );
    }
}