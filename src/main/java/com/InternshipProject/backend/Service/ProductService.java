package com.InternshipProject.backend.Service;

import com.InternshipProject.backend.Repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class ProductService {

    @Autowired
    ProductRepo pRepo;
}
