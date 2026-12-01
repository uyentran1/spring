package com.uyentran.learning.spring.springin5steps;

import com.uyentran.learning.spring.springin5steps.xml.XmlPersonDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@Configuration
@ComponentScan
public class SpringXmlApplication {

	static Logger log = LoggerFactory.getLogger(SpringXmlApplication.class);

	static void main(String[] args) {
		try (ClassPathXmlApplicationContext applicationContext =
					 new ClassPathXmlApplicationContext("application-context.xml")) {
			XmlPersonDao personDao =
					applicationContext.getBean(XmlPersonDao.class);
			log.info("personDao: {}", personDao);
			log.info("jpdcConnection: {}", personDao.getXmlJdbcConnection());

		}
	}
}
