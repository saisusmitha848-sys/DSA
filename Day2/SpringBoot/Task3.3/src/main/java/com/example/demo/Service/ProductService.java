
package com.example.demo.Service;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import com.example.demo.DAO.ProductDAO;
import com.example.demo.Model.Product;
import java.util.List;

@Service
public class ProductService {

    private final ProductDAO dao;

    public ProductService(ProductDAO dao) {
        this.dao = dao;
    }

    // Add product
    public Product addProduct(Product p) {
        return dao.save(p);
    }

    // Get all products
    public List<Product> getAllProducts() {
        return dao.getAll();
    }

    // Get product by ID
    public Product getProduct(int id) {
        return dao.getById(id).orElseThrow(() ->
            new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Product ID not found"));
    }

    // Update product
    public Product updateProduct(int id, Product p) {
        getProduct(id);
        p.setProductId(id);
        return dao.save(p);
    }

    // Delete product
    public String deleteProduct(int id) {
        getProduct(id);
        dao.delete(id);
        return "Product deleted successfully";
    }

    // Search by category
    public List<Product> getByCategory(String category) {
        return dao.getByCategory(category);
    }

    // Quantity below 10
    public List<Product> getLowStock() {
        return dao.getLowStock();
    }

    // Update price and quantity
    public Product updatePriceQuantity(
            int id, double price, int quantity) {

        Product p = getProduct(id);
        p.setPrice(price);
        p.setQuantity(quantity);

        return dao.save(p);
    }

    // Calculate total inventory value
    public double getInventoryValue() {
        double total = 0;

        for (Product p : dao.getAll()) {
            total += p.getPrice() * p.getQuantity();
        }

        return total;
    }
}
