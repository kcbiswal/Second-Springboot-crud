package com.kanha.springboot.crud.example2.repo;

import com.kanha.springboot.crud.example2.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductRepo extends JpaRepository<Product,Integer> {


    Optional<Object> findByName(String name);
}


