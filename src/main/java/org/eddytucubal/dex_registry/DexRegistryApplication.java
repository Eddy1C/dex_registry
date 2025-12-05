package org.eddytucubal.dex_registry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class DexRegistryApplication {

	public static void main(String[] args) {
		SpringApplication.run(DexRegistryApplication.class, args);
	}

}
