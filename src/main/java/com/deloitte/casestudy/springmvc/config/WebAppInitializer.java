package com.deloitte.casestudy.springmvc.config;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

/**
 * Represents the web app initializer class.
 */
public class WebAppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

    /**
     * Executes get root config classes operation.
     * @return the get root config classes result
     */
    @Override
    protected Class<?>[] getRootConfigClasses() {
        return new Class[] { PersistenceConfig.class };
    }

    /**
     * Executes get servlet config classes operation.
     * @return the get servlet config classes result
     */
    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class[] { WebMvcConfig.class };
    }

    /**
     * Executes get servlet mappings operation.
     * @return the get servlet mappings result
     */
    @Override
    protected String[] getServletMappings() {
        return new String[] { "/" };
    }
}