package com.parqueo.api.Config;


import com.parqueo.api.interceptors.HorarioInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class AppConfig implements WebMvcConfigurer {

    @Autowired
    private HorarioInterceptor horarioInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry){
        registry.addInterceptor(horarioInterceptor)
                .addPathPatterns("api/vehiculos/ingreso", "api/vehiculos/salida/**");
    }

}
