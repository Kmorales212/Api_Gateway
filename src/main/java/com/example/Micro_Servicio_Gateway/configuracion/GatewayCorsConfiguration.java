package com.example.Micro_Servicio_Gateway.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.reactive.CorsWebFilter;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;

@Configuration
public class GatewayCorsConfiguration {

    @Bean
    public CorsWebFilter corsWebFilter() {
        CorsConfiguration corsConfig = new CorsConfiguration();
        
        // ✅ AQUÍ PONEMOS TU PUERTO REAL DEL FRONTEND
        corsConfig.addAllowedOrigin("http://localhost:5173"); 
        
        corsConfig.addAllowedMethod("*"); // GET, POST, PUT, DELETE, OPTIONS
        corsConfig.addAllowedHeader("*"); // Authorization, Content-Type, etc.
        corsConfig.setAllowCredentials(true);
        
        UrlBasedCorsConfigurationSource source = 
            new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", corsConfig); // Aplica a todas las rutas del Gateway
        
        return new CorsWebFilter(source);
    }
}