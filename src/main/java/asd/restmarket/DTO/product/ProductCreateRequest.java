package asd.restmarket.DTO.product;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ProductCreateRequest(
        @NotNull
        String productName,
        @NotNull
        String productDescription,
        @NotNull
        @Positive
        BigDecimal productPrice
) {
}
