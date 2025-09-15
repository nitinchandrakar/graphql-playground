package com.glplayground.graphql_playground.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
public class CustomerOrderDto {
    private UUID id;
    private String description;

    public CustomerOrderDto(UUID id, String description) {
        this.id = id;
        this.description = description;
    }
}