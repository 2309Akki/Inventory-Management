package com.InternshipProject.backend.Repo;

import com.InternshipProject.backend.Model.Product;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<Product, Long> {

}
