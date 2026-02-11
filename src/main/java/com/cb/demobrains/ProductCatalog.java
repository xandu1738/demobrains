package com.cb.demobrains;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

import java.util.List;

@WebService(serviceName = "OrchardService",name = "Orchard")
public class ProductCatalog {
    @WebMethod
    @WebResult(name = "Fruit")
    public List<Product> getProductsList() {
        Product apple = new Product("Apple", "Red", 0.99);
        Product banana = new Product("Banana", "Yellow", 0.59);
        Product orange = new Product("Orange", "Orange", 0.79);
        return List.of(apple,orange,banana);
    }

    @WebMethod
    public List<String> getProductsListV2() {
        return List.of("Apple","Banana","Orange");
    }

    @WebMethod
    public List<Product> getProductsByColor(@WebParam(name = "color") String color) throws NotFoundException {
        if (color == null || color.isEmpty()) throw new NotFoundException("Color cannot be null");
        List<Product> products = getProductsList();
        return products.stream().filter(p -> p.getColor().equalsIgnoreCase(color)).toList();
    }
}
