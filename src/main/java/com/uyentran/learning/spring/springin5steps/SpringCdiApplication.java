package com.uyentran.learning.spring.springin5steps;

import com.uyentran.learning.spring.springin5steps.cdi.SomeCdiBusiness;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.uyentran.learning.spring.springin5steps")
public class SpringCdiApplication {

	private static final Logger LOGGER = LoggerFactory.getLogger(SpringCdiApplication.class);

	static void main(String[] args) {

		try (var applicationContext = new AnnotationConfigApplicationContext(SpringCdiApplication.class)) {

			var business = applicationContext.getBean(SomeCdiBusiness.class);

			LOGGER.info("{}, dao - {}", business, business.getSomeCdiDao());

		}
	}

}
