package com.aadiandjava;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Sort;

import com.aadiandjava.entity.Product;
import com.aadiandjava.repository.ProductRepository;

@SpringBootApplication
public class SpringBoot5Application implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringBoot5Application.class, args);
	}

	
	@Autowired
	ProductRepository productrepository;
	
	@Override
	public void run(String... args) throws Exception 
	{
		
		List<Product> products = Arrays.asList(

			    new Product(1,"T-Shirt","Clothes",1500,3),
			    new Product(2,"Jeans","Clothes",2500,5),
			    new Product(3,"Shirt","Clothes",1800,4),
			    new Product(4,"Shoes","Footwear",3000,2),
			    new Product(5,"Sandals","Footwear",1200,6),
			    new Product(6,"Watch","Accessories",5000,2),
			    new Product(7,"Cap","Accessories",800,7),
			    new Product(8,"Jacket","Clothes",4000,3),
			    new Product(9,"Socks","Clothes",300,10),
			    new Product(10,"Belt","Accessories",900,5),

			    new Product(11,"Mobile","Electronics",15000,4),
			    new Product(12,"Laptop","Electronics",55000,1),
			    new Product(13,"Keyboard","Electronics",1200,6),
			    new Product(14,"Mouse","Electronics",700,8),
			    new Product(15,"Headphones","Electronics",2500,5),
			    new Product(16,"Speaker","Electronics",3500,3),
			    new Product(17,"Bag","Accessories",2000,4),
			    new Product(18,"Wallet","Accessories",1500,6),
			    new Product(19,"Sunglasses","Accessories",1800,3),
			    new Product(20,"Perfume","Cosmetics",2200,2)
			);

//			productrepository.saveAll(products);
		
//		Sort sort=Sort.by("name").ascending();
//		productrepository.findAll(sort).forEach(i->System.out.println(i));
//		
//		Sort sort=Sort.by("name").descending();
//		productrepository.findAll(sort).forEach(i->System.out.println(i));;
		
		Sort sort=Sort.by("type").ascending();
		productrepository.findAll(sort).forEach(i->System.out.println(i));
	}

}
