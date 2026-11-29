package com.uyentran.learning.spring.springin5steps;

import com.uyentran.learning.spring.springin5steps.cdi.SomeCdiBusiness;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class SpringCdiApplication {

	private static final Logger LOGGER = LoggerFactory.getLogger(SpringCdiApplication.class);

	static void main(String[] args) {

		try (var applicationContext = new AnnotationConfigApplicationContext(SpringCdiApplication.class)) {

			var business = applicationContext.getBean(SomeCdiBusiness.class);

			LOGGER.info("{}, dao - {}", business, business.getSomeCdiDao());

		}
	}

}
