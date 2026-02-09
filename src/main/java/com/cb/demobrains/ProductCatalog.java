package com.cb.demobrains;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

import java.util.List;

@WebService
public class ProductCatalog {
    @WebMethod
    public List<String> getProductsList() {
        return List.of("Apple", "Banana", "Orange");
    }
}
