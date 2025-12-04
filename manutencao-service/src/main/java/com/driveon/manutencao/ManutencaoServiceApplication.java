package com.driveon.manutencao;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
@SpringBootApplication
@EnableDiscoveryClient
public class ManutencaoServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(ManutencaoServiceApplication.class, args);
    }
}
