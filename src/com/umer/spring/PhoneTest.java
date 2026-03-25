package com.umer.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

// Author: Umer Haider
// Week 2 Example: Spring Maven App to show Constructor Dependency Injection based on the java annotation configuration
// Date: 15-Sep-25

// Main test class to run the Spring application
public class PhoneTest {
	
    public static void main(String[] args) {
		
        // Load Spring configuration using Java-based configuration (AppConfig class)
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		
        // Retrieve the PhoneCatalog bean from the Spring container
        PhoneCatalog catalog = context.getBean(PhoneCatalog.class);
		
        // Call the method to display the catalog message
        catalog.showCatalog();
    }

}
