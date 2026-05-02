package id.my.apm.spring_boot_restful_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import id.my.apm.spring_boot_restful_api.interfaces.http.api.resolver.CourierArgumentResolver;
import id.my.apm.spring_boot_restful_api.interfaces.http.api.resolver.SellerArgumentResolver;
import id.my.apm.spring_boot_restful_api.interfaces.http.api.resolver.UserArgumentResolver;

import java.util.List;

@Configuration
public class WebConfiguration implements WebMvcConfigurer {

    @Autowired
    private UserArgumentResolver userArgumentResolver;

    @Autowired
    private CourierArgumentResolver courierArgumentResolver;

    @Autowired
    private SellerArgumentResolver sellerArgumentResolver;

    @Override
    public void addArgumentResolvers(List<HandlerMethodArgumentResolver> resolvers) {
        WebMvcConfigurer.super.addArgumentResolvers(resolvers);
        resolvers.add(userArgumentResolver);
        resolvers.add(courierArgumentResolver);
        resolvers.add(sellerArgumentResolver);
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:./uploads/");
    }
}
