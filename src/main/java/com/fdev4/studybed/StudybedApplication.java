package com.fdev4.studybed;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
//(exclude={DataSourceAutoConfiguration.class})
public class StudybedApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudybedApplication.class, args);
	}

}
