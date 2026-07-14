package org.demo.springbootvalidations.model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.demo.springbootvalidations.customvalidations.ValidPhoneNumber;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {

    @NotNull(message = "Employee ID cannot be null")
    @Positive(message = "Employee ID must be positive")
    private Integer id;

    @NotBlank(message = "Name cannot be blank")
    @Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters")
    private String name;

    @NotEmpty(message = "Department cannot be empty")
    private String department;

    @Email(message = "Please provide a valid email address")
    @NotBlank(message = "Email cannot be blank")
    private String email;

    @Min(value = 18, message = "Age must be at least 18")
    @Max(value = 60, message = "Age cannot be greater than 60")
    private Integer age;

    @Past(message = "Date of birth must be in the past")
    private LocalDate dateOfBirth;

    @Future(message = "Contract end date must be in the future")
    private LocalDate contractEndDate;

    @Pattern(
            regexp = "^[A-Za-z]+$",
            message = "City must contain only letters"
    )
    private String city;

    @Digits(
            integer = 7,
            fraction = 2,
            message = "Salary can have maximum 7 integer digits and 2 decimal digits"
    )
    private Double salary;

    @ValidPhoneNumber
    private String phoneNumber;
}
