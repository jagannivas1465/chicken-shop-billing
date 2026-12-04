package com.jagannivas.chickenshop.product;

import com.jagannivas.chickenshop.common.DuplicateResourceException;
import com.jagannivas.chickenshop.common.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public ProductResponse create(ProductRequest request) {
        if (repository.existsBySkuIgnoreCase(request.sku())) {
            throw new DuplicateResourceException("SKU already exists: " + request.sku());
        }
        Product product = new Product(
                request.name().trim(),
                request.sku().trim().toUpperCase(),
                request.pricePerKg(),
                request.unit(),
                request.active() == null || request.active()
        );
        return ProductResponse.from(repository.save(product));
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> findAll() {
        return repository.findAllByOrderByNameAsc().stream()
                .map(ProductResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProductResponse findById(Long id) {
        return ProductResponse.from(getProduct(id));
    }

    public ProductResponse update(Long id, ProductRequest request) {
        Product product = getProduct(id);
        if (repository.existsBySkuIgnoreCaseAndIdNot(request.sku(), id)) {
            throw new DuplicateResourceException("SKU already exists: " + request.sku());
        }
        product.update(
                request.name().trim(),
                request.sku().trim().toUpperCase(),
                request.pricePerKg(),
                request.unit(),
                request.active() == null || request.active()
        );
        return ProductResponse.from(repository.save(product));
    }

    public void deactivate(Long id) {
        Product product = getProduct(id);
        product.update(product.getName(), product.getSku(),
                product.getPricePerKg(), product.getUnit(), false);
        repository.save(product);
    }

    private Product getProduct(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
    }
}
