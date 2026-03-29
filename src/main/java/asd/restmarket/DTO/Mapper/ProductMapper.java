package asd.restmarket.DTO.Mapper;

import asd.restmarket.DTO.product.ProductCreateRequest;
import asd.restmarket.DTO.product.ProductDTO;
import asd.restmarket.Entity.ProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(target = "productId", ignore = true)
    @Mapping(target = "productCreateDate", ignore = true)
    ProductEntity toProductEntity(ProductCreateRequest productCreateRequest);

    @Mapping(target = "id", source = "productId")
    ProductDTO toProductDTO(ProductEntity productEntity);

    List<ProductDTO> toListProductDTO(List<ProductEntity> productEntityList);
}
