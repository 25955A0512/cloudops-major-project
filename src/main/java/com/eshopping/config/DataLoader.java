package com.eshopping.config;

import com.eshopping.model.Product;
import com.eshopping.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(ProductRepository repo) {
        return args -> {
            repo.save(new Product("Laptop", 55000));
            repo.save(new Product("Mobile", 25000));
            repo.save(new Product("Headphones", 2000));
            repo.save(new Product("Keyboard", 1500));
        };
    }
}
