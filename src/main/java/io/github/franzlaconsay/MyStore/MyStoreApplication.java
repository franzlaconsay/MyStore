package io.github.franzlaconsay.MyStore;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import io.github.franzlaconsay.MyStore.model.Product;
import io.github.franzlaconsay.MyStore.repository.ProductRepository;

@SpringBootApplication
public class MyStoreApplication {

	public static void main(String[] args) {
		SpringApplication.run(MyStoreApplication.class, args);
		System.out.println("MyStore!");
	}

	@Bean
    CommandLineRunner initProducts(ProductRepository productRepository) {
        return _ -> {
            if (productRepository.count() == 0) {
                productRepository.save(new Product(null, "Laptop", 34999.00, null, "/images/laptop.jpg"));
                productRepository.save(new Product(null, "Wireless Mouse", 799.00, null, "/images/mouse.jpg"));
                productRepository.save(new Product(null, "Mechanical Keyboard", 2899.00, null, "/images/keyboard.jpg"));
                productRepository.save(new Product(null, "Smartwatch", 4999.00, null, "/images/smartwatch.jpg"));
                productRepository.save(new Product(null, "Bluetooth Speaker", 1599.00, null, "/images/speaker.jpg"));
            }
        };
    }
}
