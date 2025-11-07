package com.example.BookManagement.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookDTO {


    @NotBlank(message = "Title cannot be blank")
    private String title;


    @NotBlank(message = "Author cannot be blank")
    private String author;

    private String category;

    @Min(value = 1, message = "Price must be greater than 0")
    private double price;
}
