
package com.example.demo.Controller;

import org.springframework.web.bind.annotation.*;
import com.example.demo.Model.Product;
import com.example.demo.Service.ProductService;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // POST - Add product
    @PostMapping
    public Product add(@RequestBody Product p) {
        return service.addProduct(p);
    }

    // GET - All products
    @GetMapping
    public List<Product> getAll() {
        return service.getAllProducts();
    }

    // GET - Product by ID
    @GetMapping("/{id}")
    public Product getById(@PathVariable int id) {
        return service.getProduct(id);
    }

    // PUT - Update product
    @PutMapping("/{id}")
    public Product update(@PathVariable int id,
                          @RequestBody Product p) {
        return service.updateProduct(id, p);
    }

    // DELETE - Product
    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        return service.deleteProduct(id);
    }

    // Search by category
    @GetMapping("/category/{category}")
    public List<Product> getByCategory(
            @PathVariable String category) {
        return service.getByCategory(category);
    }

    // Low stock products
    @GetMapping("/lowstock")
    public List<Product> getLowStock() {
        return service.getLowStock();
    }

    // Update price and quantity
    @PatchMapping("/{id}/stock")
    public Product updateStock(
            @PathVariable int id,
            @RequestBody StockUpdateRequest data) {
        return service.updatePriceQuantity(
            id, data.price(), data.quantity());
    }

    // Total inventory value
    @GetMapping("/inventory-value")
    public double inventoryValue() {
        return service.getInventoryValue();
    }

    public record StockUpdateRequest(double price, int quantity) {
    }
}
