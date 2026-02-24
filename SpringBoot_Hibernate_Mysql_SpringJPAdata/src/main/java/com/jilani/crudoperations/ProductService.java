package com.jilani.crudoperations;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class ProductService {

	@Autowired
	private ProductRepository pr;

	public ProductEntity saveProduct(ProductEntity product) {
		return pr.save(product);
	}

	public List<ProductEntity> saveProducts(List<ProductEntity> products) {

		return pr.saveAll(products);
	}

	public List<ProductEntity> getProducts() {
		return pr.findAll();

	}

	public ProductEntity getProductById(int id) {

		return pr.findById(id).orElse(null);
	}

	public ProductEntity getProductByName(String name) {

		return pr.findByName(name);
	}
	
	public ProductEntity updateProduct(ProductEntity product) {
		
		ProductEntity existingProduct=pr.findById(product.getId()).orElse(null);
		existingProduct.setName(product.getName());
		existingProduct.setPrice(product.getPrice());
		existingProduct.setQuantity(product.getQuantity());
		
		return pr.save(existingProduct);
		
	}
	
	public String deleteProduct(int did) {
		 pr.deleteById(did);
		 return "product is deleted";
	}

}
