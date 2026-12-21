
package com.shuvora.entity;

import com.shuvora.domain.HomeCategorySection;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "home_categories")
@Getter
@Setter
@NoArgsConstructor
public class HomeCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long homeCategoryId;

    private String name;

    private String image;

    private String category;

    @Enumerated(EnumType.STRING)
    private HomeCategorySection section;
}
