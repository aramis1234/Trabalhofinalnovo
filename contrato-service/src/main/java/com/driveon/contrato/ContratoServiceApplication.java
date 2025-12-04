package com.driveon.contrato;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
@SpringBootApplication
@EnableDiscoveryClient
public class ContratoServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(ContratoServiceApplication.class, args);
    }
}
