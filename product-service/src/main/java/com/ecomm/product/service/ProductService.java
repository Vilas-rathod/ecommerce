package com.ecomm.product.service;

import com.ecomm.product.entity.Brand;
import com.ecomm.product.entity.Category;
import com.ecomm.product.entity.Product;
import com.ecomm.product.repository.BrandRepository;
import com.ecomm.product.repository.CategoryRepository;
import com.ecomm.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final BrandRepository brandRepository;

    public Page<Product> getProducts(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return productRepository.findAll(pageable);
    }

    public Product getProduct(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));
    }

    @Transactional
    public Product createProduct(Product product) {
        if (product.getCategory() != null && product.getCategory().getId() != null) {
            Category category = categoryRepository.findById(product.getCategory().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Category not found"));
            product.setCategory(category);
        }
        if (product.getBrand() != null && product.getBrand().getId() != null) {
            Brand brand = brandRepository.findById(product.getBrand().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Brand not found"));
            product.setBrand(brand);
        }
        return productRepository.save(product);
    }

    @Transactional
    public Product updateProduct(Long id, Product updated) {
        Product existing = getProduct(id);
        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setPrice(updated.getPrice());
        existing.setActive(updated.isActive());
        if (updated.getCategory() != null && updated.getCategory().getId() != null) {
            existing.setCategory(categoryRepository.findById(updated.getCategory().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Category not found")));
        }
        if (updated.getBrand() != null && updated.getBrand().getId() != null) {
            existing.setBrand(brandRepository.findById(updated.getBrand().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Brand not found")));
        }
        return productRepository.save(existing);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    public List<Category> getCategories() {
        return categoryRepository.findAll();
    }

    public List<Brand> getBrands() {
        return brandRepository.findAll();
    }
}
