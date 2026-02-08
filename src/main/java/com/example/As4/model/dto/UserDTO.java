package com.example.As4.model.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDTO {

    private String itemName;
    private String category;
    private double pricePerDay;
    private boolean available;
}