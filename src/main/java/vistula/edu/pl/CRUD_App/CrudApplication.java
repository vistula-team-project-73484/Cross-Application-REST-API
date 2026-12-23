package vistula.edu.pl.CRUD_App;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;

@SpringBootApplication
public class CrudApplication {

    public static void main(String[] args) {
        SpringApplication.run(CrudApplication.class, args);
    }

    @Bean
    public CommandLineRunner loadData(ProductRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Product("Wireless Headphones", "Bluetooth, black",
                        new BigDecimal("49.99"), 20));
                repository.save(new Product("USB-C Cable", "1 m, braided",
                        new BigDecimal("7.50"), 100));
            }
        };
    }
}