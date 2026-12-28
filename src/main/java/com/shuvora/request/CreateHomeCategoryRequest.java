package com.shuvora.request;

import com.shuvora.domain.HomeCategorySection;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

    @Getter
    @Setter
    @NoArgsConstructor
    public class CreateHomeCategoryRequest {

        @NotBlank(message = "Name is required")
        private String name;

        @NotBlank(message = "Image is required")
        private String image;

        @NotBlank(message = "Category is required")
        private String category;

        @NotNull(message = "Section is required")
        private HomeCategorySection section;
}
