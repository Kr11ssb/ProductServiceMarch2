package dev.karan.productservicemarch2.services;

import dev.karan.productservicemarch2.dtos.CreateProductRequestDTO;
import dev.karan.productservicemarch2.models.Product;

import java.util.List;

public interface ProductService {

    List<Product> getAllProducts();

    Product getSingleProduct(long id);


    Product createProduct(CreateProductRequestDTO createProductRequestDTO);
}
