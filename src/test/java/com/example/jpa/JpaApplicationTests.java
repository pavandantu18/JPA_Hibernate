package com.example.jpa;

import com.example.jpa.entities.ProductEntity;
import com.example.jpa.repositories.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@SpringBootTest
class JpaApplicationTests {

	@Autowired
	ProductRepository productRepository;

	@Test
	void contextLoads() {
	}

	@Test
	void testRepository() {
		ProductEntity productEntity = ProductEntity.builder()
				.sku("nestle23425")
				.title("Nestle Chocolatee")
				.price(BigDecimal.valueOf(12345.45))
				.quantity(12)
				.build();
		ProductEntity savedProductEntity = productRepository.save(productEntity);
		System.out.println(savedProductEntity);
	}

//	@Test
//	void getRepository() {
//		List<ProductEntity> entities = productRepository.findAll();
//		System.out.println(entities);
//	}

	@Test
	void findRepository() {
//		List<ProductEntity> entities = productRepository.findByTitle("Pepsi");
		List<ProductEntity> entities = productRepository.findByCreatedAtAfter(
				LocalDateTime.of(2025,1,1,0,0,0)
		);
		System.out.println(entities);
	}

	@Test
	void getRepository() {
//		List<ProductEntity> entities = productRepository.findByCreatedAtAfter(
//				LocalDateTime.of(2025, 1, 1, 0, 0, 0 ));
//		List<ProductEntity> entities = productRepository.findByQuantityGreaterThanOrPriceLessThan(4, BigDecimal.valueOf(23.45));

//		List<ProductEntity> entities = productRepository.findByTitleLike("Pepsi");

//		List<ProductEntity> entities = productRepository.findByTitleContainingIgnoreCase("maz");

//		System.out.println(entities);
		Optional<ProductEntity> entities = productRepository.findByTitleAndPrice("Pepsi",BigDecimal.valueOf(14.4));
		entities.ifPresent(System.out::println);
	}
}
