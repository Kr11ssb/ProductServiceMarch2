package dev.karan.productservicemarch2.services;

import dev.karan.productservicemarch2.dtos.CreateProductRequestDTO;
import dev.karan.productservicemarch2.models.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class FakeStoreProductService implements ProductService{

    private RestTemplate restTemplate; //using this you'll able to call 3rd party api

    public FakeStoreProductService(RestTemplate restTemplate){
        this.restTemplate=restTemplate;
    }

    @Override
    public List<Product> getAllProducts() {
        return List.of();
    }

    @Override
    public Product createProduct(CreateProductRequestDTO createProductRequestDTO) {
        return null;
    }

    @Override
    public Product getSingleProduct(long id) {
        restTemplate.getForObject("https://fakestoreapi.com/products/" + id,
                FakeStoreProductDTO.class);
        return null;
    }
}
