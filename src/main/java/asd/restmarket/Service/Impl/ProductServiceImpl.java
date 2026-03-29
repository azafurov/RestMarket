package asd.restmarket.Service.Impl;

import asd.restmarket.DTO.Mapper.ProductMapper;
import asd.restmarket.DTO.product.ProductCreateRequest;
import asd.restmarket.DTO.product.ProductDTO;
import asd.restmarket.Repository.ProductEntityRepository;
import asd.restmarket.Service.ProductService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductEntityRepository productRepository;
    private final ProductMapper productMapper;
    @Override
    public List<ProductDTO> getAll() {
        var productEntityList = productRepository.findAll();
        return productMapper.toListProductDTO(productEntityList);
    }

    @Override
    public ProductDTO findById(Long id) {
        var productEntity = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Not Found"));
        return productMapper.toProductDTO(productEntity);
    }

    @Override
    public ProductDTO findByName(String name) {
        var productEntity = productRepository.findByProductName(name)
                .orElseThrow(() -> new IllegalArgumentException("Not Found"));
        return productMapper.toProductDTO(productEntity);
    }

    @Transactional
    @Override
    public void createProduct(ProductCreateRequest productCreateRequest) {
        var product = productMapper.toProductEntity(productCreateRequest);
        productRepository.save(product);
    }


    @Override
    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }
}
