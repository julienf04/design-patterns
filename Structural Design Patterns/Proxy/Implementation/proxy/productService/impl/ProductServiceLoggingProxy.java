package proxy.productService.impl;

import java.util.List;
import proxy.Product;
import proxy.productService.IProductService;

public class ProductServiceLoggingProxy implements IProductService {
    ProductService realProductService;

    public ProductServiceLoggingProxy() {
        realProductService = new ProductService();
    }

    @Override
    public List<Product> GetAllProducts() {
        System.out.println("Before GetAllProducts()");
        List<Product> p = realProductService.GetAllProducts();
        System.out.println("After GetAllProducts()");
        return p;
    }
}
