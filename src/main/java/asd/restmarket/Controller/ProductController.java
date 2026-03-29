package asd.restmarket.Controller;

import asd.restmarket.DTO.product.ProductCreateRequest;
import asd.restmarket.DTO.product.ProductDTO;
import asd.restmarket.Service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/product")
public class ProductController {
    private final ProductService productService;

    @GetMapping("/")
    public List<ProductDTO> getAll() {
        return productService.getAll();
    }

    @GetMapping("/{id:\\d+}")
    public ProductDTO getProductById(@PathVariable Long id) {
        return productService.findById(id);
    }

    @PostMapping("/")
    public void createProduct(@RequestBody ProductCreateRequest productCreateRequest) {
        productService.createProduct(productCreateRequest);
    }

    @DeleteMapping("/{id:\\d+}")
    public void deleteById(@PathVariable Long id) {
        productService.deleteById(id);
    }
}
