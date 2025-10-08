package com.turkcell.ecommerce_cqrs;

import com.turkcell.ecommerce_cqrs.domain.Money;
import com.turkcell.ecommerce_cqrs.domain.Product;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args){
        Product product= Product.create(
                "ürün1",
                "açıklama",
                new Money(BigDecimal.valueOf(100),"try"),
                100
        );
        System.out.println(product.name());
    }
}
