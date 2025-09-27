package com.nit.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ImportResource;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan("com.nit")
//@PropertySource("com/nt/commons/myFile.properties")
@ImportResource("com/nit/config/applicationContext.xml")
public class AppConfig {

}
