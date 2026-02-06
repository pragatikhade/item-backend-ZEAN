package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Item {

   // @Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
   @NotBlank(message="id required")
    private Long id;

    @NotBlank(message="Name required")
    private String name;

    @NotBlank(message="Description required")
    private String description;

    @Positive(message="Price must be > 0")
    private double price;

    public @NotBlank(message = "id required") Long getId() {
        return id;
    }
// getters setters


    public void setId(@NotBlank(message = "id required") Long id) {
        this.id = id;
    }

    public @NotBlank(message = "Name required") String getName() {
        return name;
    }

    public void setName(@NotBlank(message = "Name required") String name) {
        this.name = name;
    }

    public @NotBlank(message = "Description required") String getDescription() {
        return description;
    }

    public void setDescription(@NotBlank(message = "Description required") String description) {
        this.description = description;
    }

    @Positive(message = "Price must be > 0")
    public double getPrice() {
        return price;
    }

    public void setPrice(@Positive(message = "Price must be > 0") double price) {
        this.price = price;
    }
}
