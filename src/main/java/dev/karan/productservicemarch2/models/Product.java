package dev.karan.productservicemarch2.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Product {

    private int id;
    private String title;
    private String description;
    private int price;
    private Category category;
    private String imageUrl;

}
