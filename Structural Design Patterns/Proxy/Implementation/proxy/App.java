package proxy;

import java.util.List;
import proxy.productService.IProductService;
import proxy.productService.impl.ProductServiceLoggingProxy;

public class App {
    public static void main(String[] args) {
        IProductService productService = new ProductServiceLoggingProxy();
        List<Product> products = productService.GetAllProducts();
        System.out.println(products);
    }
}
