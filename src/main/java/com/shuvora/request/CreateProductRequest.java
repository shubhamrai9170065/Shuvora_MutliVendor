
package com.shuvora.request;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class CreateProductRequest {

    @NotBlank(message = "Product title is required")
    private String title;

    @NotBlank(message = "Product description is required")
    private String description;

    @NotNull(message = "MRP price is required")
    @Positive(message = "MRP price must be greater than zero")
    private Integer mrpPrice;

    @NotNull(message = "Selling price is required")
    @Positive(message = "Selling price must be greater than zero")
    private Integer sellingPrice;

    @NotNull(message = "Product quantity is required")
    @PositiveOrZero(message = "Quantity cannot be negative")
    private Integer quantity;

    @NotBlank(message = "Product color is required")
    private String color;

    @NotEmpty(message = "At least one product image is required")
    private List<@NotBlank(message = "Image URL cannot be blank") String> images;

    @NotBlank(message = "Category level 1 is required")
    private String category1;

    @NotBlank(message = "Category level 2 is required")
    private String category2;

    @NotBlank(message = "Category level 3 is required")
    private String category3;

    @NotBlank(message = "Product size is required")
    private String sizes;
}
