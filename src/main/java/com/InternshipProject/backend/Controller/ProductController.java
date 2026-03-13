package com.InternshipProject.backend.Controller;


import com.InternshipProject.backend.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    ProductService pService;

    @GetMapping("{id}")
    public String greeting(@PathVariable int id){
        return "THis is home page "+id;
    }
}
