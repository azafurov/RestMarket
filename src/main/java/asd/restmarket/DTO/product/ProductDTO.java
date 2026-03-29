package asd.restmarket.DTO.product;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductDTO(
        Long id,
        @NotNull
        String productName,
        @NotNull
        String productDescription,
        @NotNull
        BigDecimal productPrice,
        LocalDateTime productCreateDate
) {
}
