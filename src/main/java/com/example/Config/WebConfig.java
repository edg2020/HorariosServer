
package com.example.Config;

import com.example.Middleware.AdminInterceptor;
import com.example.Middleware.ProfesorInterceptor;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final AdminInterceptor adminInterceptor;
    private final ProfesorInterceptor profesorInterceptor;

    public WebConfig(
            AdminInterceptor adminInterceptor,
            ProfesorInterceptor profesorInterceptor) {
        this.adminInterceptor = adminInterceptor;
        this.profesorInterceptor = profesorInterceptor;
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOriginPatterns("*")
                .allowedMethods("*")
                .allowedHeaders("*")
                .maxAge(3600);
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        registry.addInterceptor(adminInterceptor)
                .addPathPatterns(
                        "/api/admin",
                        "/api/admin/**"
                );

        registry.addInterceptor(profesorInterceptor)
                .addPathPatterns(
                        "/api/profesor",
                        "/api/profesor/**",
                        "/api/solicitud",
                        "/api/solicitud/**",
                        "/api/calendario",
                        "/api/calendario/**"
                );
    }
}