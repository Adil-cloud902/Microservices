package net.youssfi.inventoryservice;

import net.youssfi.inventoryservice.entities.Product;
import net.youssfi.inventoryservice.repository.ProductRepository;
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
					.name("pc").price(2500.0).quantity(20).build());
			productRepository.save(Product.builder()
					.name("printer").price(1100.0).quantity(10).build());
			productRepository.save(Product.builder()
					.name("smart phone").price(11000.0).quantity(1000).build());
		};
	}
}
