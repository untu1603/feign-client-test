package org.test.feignclienttest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class FeignClientTestApplication {

	public static void main(String[] args) {
		SpringApplication.run(FeignClientTestApplication.class, args);
	}

}
