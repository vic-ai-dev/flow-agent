package com.flowagent;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.flowagent.mapper")
public class FlowAgentApplication {

	public static void main(String[] args) {
		SpringApplication.run(FlowAgentApplication.class, args);
	}

}
