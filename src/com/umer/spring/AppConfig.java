package com.umer.spring;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// It tells Spring that this class contains @Bean definitions
@Configuration
public class AppConfig {
	
    // Define a bean of type Products (actually SmartPhones)
    @Bean
    public Products smartPhones() {
        return new SmartPhones();
    }

    // Define a bean of type PhoneCatalog
    // It calls the smartPhones() method to inject the SmartPhones bean
    @Bean
    public PhoneCatalog phoneCatalog() {
        return new PhoneCatalog(smartPhones());
    }

}
