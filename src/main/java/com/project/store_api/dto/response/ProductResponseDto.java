package com.project.store_api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Setter;

@Data
@AllArgsConstructor
@Builder
public class ProductResponseDto {

    private String name;

    private String description;

    private Double price;

    private Integer stock;

    private Long categoryId;
}
