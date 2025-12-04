package com.driveon.faturamento;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
@SpringBootApplication
@EnableDiscoveryClient
public class FaturamentoServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(FaturamentoServiceApplication.class, args);
    }
}
