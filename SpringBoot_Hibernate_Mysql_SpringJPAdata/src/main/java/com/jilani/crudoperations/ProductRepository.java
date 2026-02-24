package com.jilani.crudoperations;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Integer> {

	public ProductEntity findByName(String name);
	
	
}
