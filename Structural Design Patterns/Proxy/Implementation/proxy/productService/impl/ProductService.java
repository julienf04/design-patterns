package proxy.productService.impl;

import java.util.List;
import proxy.Product;
import proxy.productService.IProductService;

public class ProductService implements IProductService {
    @Override
    public List<Product> GetAllProducts() {
        // Since this is just an example,
        // it doesn't actually return the products,
        // so I'm just leaving a placeholder here.
        return List.of();
    }
}
