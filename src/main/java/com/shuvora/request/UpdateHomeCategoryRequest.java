package com.shuvora.request;

import com.shuvora.domain.HomeCategorySection;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateHomeCategoryRequest {
    private String name;
    private String image;
    private String category;
    private HomeCategorySection section;
}
