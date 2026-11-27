
package com.splitcart.product.service;

import com.splitcart.product.api.model.Availability;
import com.splitcart.product.api.model.Product;
import com.splitcart.product.repo.ProductRepository;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/*
    implementar los metodos list, getById y availability usando el repositorio ProductRepository
 */
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    @Override
    public Flux<Product> list(String category, BigDecimal maxPrice, Integer page, Integer size) {
        int p = (page == null || page < 0) ? 0 : page;
        int s = (size == null || size <= 0) ? 10 : size;

        return repository.findAll()
                .filter(e -> category == null || category.equalsIgnoreCase(e.getCategory()))
                .filter(e -> maxPrice == null
                        || (e.getPrice() != null && e.getPrice().compareTo(maxPrice) <= 0))
                .skip((long) p * s)
                .take(s)
                .map(this::toDto);
    }

    private Product toDto(com.splitcart.product.model.Product e) {
        return new Product()
                .id(e.getId())
                .name(e.getName())
                .category(e.getCategory())
                .price(e.getPrice());
    }
}
