package vistula.edu.pl.CRUD_App;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductRestController {
    private final ProductRepository repository;

    public ProductRestController(ProductRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Product> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product create(@RequestBody Product body) {
        validate(body);
        return repository.save(new Product(body.getName(), body.getDescription(),
                body.getPrice(), body.getStock()));
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product body) {
        Product product = getById(id);
        validate(body);
        product.setName(body.getName());
        product.setDescription(body.getDescription());
        product.setPrice(body.getPrice());
        product.setStock(body.getStock());
        return repository.save(product);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        repository.delete(getById(id));
    }

    private void validate(Product p) {
        if (p.getName() == null || p.getName().isBlank() || p.getPrice() == null
                || p.getPrice().signum() < 0 || p.getStock() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
    }
}