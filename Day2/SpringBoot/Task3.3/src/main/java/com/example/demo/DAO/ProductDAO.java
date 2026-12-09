
package com.example.demo.DAO;

import org.springframework.stereotype.Repository;
import com.example.demo.Model.Product;
import com.example.demo.Repository.ProductRepository;
import java.util.List;
import java.util.Optional;

@Repository
public class ProductDAO {

    private final ProductRepository repo;

    public ProductDAO(ProductRepository repo) {
        this.repo = repo;
    }

    public Product save(Product p) {
        return repo.save(p);
    }

    public List<Product> getAll() {
        return repo.findAll();
    }

    public Optional<Product> getById(int id) {
        return repo.findById(id);
    }

    public void delete(int id) {
        repo.deleteById(id);
    }

    public List<Product> getByCategory(String category) {
        return repo.findByCategory(category);
    }

    public List<Product> getLowStock() {
        return repo.findByQuantityLessThan(10);
    }
}
