package net.lahmidi.inventoryservice;

import net.lahmidi.inventoryservice.entities.Product;
import net.lahmidi.inventoryservice.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(ProductRepository productRepository) {
        return args -> {
            productRepository.save(Product.builder()
                            .name("Computer")
                            .price(3400)
                            .quantity(12)
                    .build());
            productRepository.save(Product.builder()
                    .name("Printer")
                    .price(2300)
                    .quantity(8)
                    .build());
            productRepository.save(Product.builder()
                    .name("SmartPhone")
                    .price(5400)
                    .quantity(15)
                    .build());
        };
    }

}
