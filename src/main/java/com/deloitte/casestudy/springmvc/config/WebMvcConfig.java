package com.deloitte.casestudy.springmvc.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.view.InternalResourceViewResolver;
import org.springframework.validation.Validator;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

/**
 * Represents the web mvc config class.
 */
@Configuration
@EnableWebMvc
@ComponentScan(basePackages = "com.deloitte.casestudy.springmvc")
public class WebMvcConfig implements WebMvcConfigurer {

    /**
     * Executes view resolver operation.
     * @return the view resolver result
     */
    @Bean
    public InternalResourceViewResolver viewResolver() {

        InternalResourceViewResolver resolver =
                new InternalResourceViewResolver();

        resolver.setPrefix("/WEB-INF/views/");
        resolver.setSuffix(".jsp");

        return resolver;
    }

    /**
     * Executes add resource handlers operation.
     * @param registry the registry
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        registry.addResourceHandler("/resources/**")
                .addResourceLocations("/resources/");
    }

    /**
     * Executes message source operation.
     * @return the message source result
     */
    @Bean
    public ResourceBundleMessageSource messageSource() {

        ResourceBundleMessageSource source =
                new ResourceBundleMessageSource();

        source.setBasename("messages");

        return source;
    }

    /**
     * Executes validator operation.
     * @return the validator result
     */
    @Bean
    public LocalValidatorFactoryBean validator() {

        LocalValidatorFactoryBean bean =
                new LocalValidatorFactoryBean();

        bean.setValidationMessageSource(messageSource());

        return bean;
    }

    /**
     * Executes get validator operation.
     * @return the get validator result
     */
    @Override
    public Validator getValidator() {
        return validator();
    }
}