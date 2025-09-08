package com.zeromatrix.microservices.api.gateway.appn;

import org.springframework.boot.SpringApplication;

public class TestZeroMatrixBackEndMicroserviceApplication {

	public static void main(String[] args) {
		SpringApplication.from(ZeroMatrixBackEndMicroserviceApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
