package com.jvlcode.jvlcart.seed;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.jvlcode.jvlcart.entity.Product;
import com.jvlcode.jvlcart.repository.ProductRepository;

@Component
public class ProductSeeder implements CommandLineRunner {
	
	@Autowired
	private  ProductRepository productRepository;

	@Override
	public void run(String... args) throws Exception {
		
		if(productRepository.count() == 0) {
			List<Product> demoProducts = List.of(new Product(null,"Apple iPhone 15", 799.0, "SmartPhone a16 chip","electronic pho",4.8,"Amazon", 5, List.of("/products/1.jpg")),
					                            new Product(null,"oppo", 882.0, "SmartPhone a7 chip","phone",3.8,"Amazon", 3,List.of("/products/2.webp")),
					                            new Product(null,"sumsang", 535.0, "SmartPhone a77 chip","autio",5.8,"Amazon", 4,List.of("/products/3.jpg")),
					                            new Product(null,"one plus", 243.0, "SmartPhone a23 chip","buds",3.8,"Amazon", 3, List.of("/products/4.jpg")),
					                            new Product(null,"oppo", 882.0, "SmartPhone a7 chip","phone",3.8,"Amazon", 3,null),
					                            new Product(null,"one plus", 243.0, "SmartPhone a23 chip","buds",3.8,"Amazon", 3, null),
					                            new Product(null,"oppo", 882.0, "SmartPhone a7 chip","phone",3.8,"Amazon", 3, null),
					                            new Product(null,"sumsang", 535.0, "SmartPhone a77 chip","autio",5.8,"Amazon", 4, null));
			
			productRepository.saveAll(demoProducts);
			System.out.println("Seeder demo Products");
		}else {
			System.out.println("Products already Exist!");
		}
		
		
	}
	
}
