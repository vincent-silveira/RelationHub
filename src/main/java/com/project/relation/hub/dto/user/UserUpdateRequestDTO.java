package com.project.relation.hub.dto.user;


import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserUpdateRequestDTO {

    @NotBlank( message = "Name cannot be empty")
    @Size(min = 2, max = 100,
            message = "Name must contain between 2 and 100 characters")
    private String name;

    @NotBlank (message = "Email cannot be empty")
    @Email( message = "Enter a valid email address")
    @Size(max = 150,
            message = "Email must not exceed 150 characters")
    private String email;
}
