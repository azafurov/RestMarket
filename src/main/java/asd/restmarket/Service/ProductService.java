package asd.restmarket.Service;

import asd.restmarket.DTO.product.ProductCreateRequest;
import asd.restmarket.DTO.product.ProductDTO;

import java.util.List;


public interface ProductService {
    List<ProductDTO> getAll();
    ProductDTO findById(Long id);
    ProductDTO findByName(String name);
    void createProduct(ProductCreateRequest productCreateRequest);
    void deleteById(Long id);
}
