package com.example.techshop.domain.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDTO {
    private long id;
    private String title;
    private String coverImage; // URL hoặc tên file ảnh

    public ProductDTO() {
    }

    public ProductDTO(long id, String title, String coverImage) {
        this.id = id;
        this.title = title;
        this.coverImage = coverImage;
    }

}
