package re.bai3_ss10.controller;



import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import re.bai3_ss10.dto.ProductRequest;
import re.bai3_ss10.entity.Product;
import re.bai3_ss10.repository.ProductRepository;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductRepository productRepository;

    @PostMapping
    public Product create(
            @Valid @RequestBody ProductRequest request
    ) {

        Product product = new Product(
                null,
                request.getName(),
                request.getQuantity(),
                request.getSku()
        );

        return productRepository.save(product);
    }
}