package com.example.contactform.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Contact Form Request")
public class ContactDTO {
    
    @Schema(description = "Contact ID", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;
    
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    @Schema(description = "Contact person name", example = "John Doe", requiredMode = Schema.RequiredMode.REQUIRED)
    private String name;
    
    @NotBlank(message = "Mobile number is required")
    @Pattern(regexp = "^[0-9]{10,15}$", message = "Mobile number must be between 10 and 15 digits")
    @Schema(description = "Mobile number", example = "9876543210", requiredMode = Schema.RequiredMode.REQUIRED)
    private String mobileNumber;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    @Schema(description = "Email address", example = "john.doe@example.com", requiredMode = Schema.RequiredMode.REQUIRED)
    private String email;
    
    @Size(max = 100, message = "Company name must not exceed 100 characters")
    @Schema(description = "Company name", example = "Acme Corporation")
    private String companyName;
    
    @Size(max = 1000, message = "Message must not exceed 1000 characters")
    @Schema(description = "Optional message", example = "I'm interested in your products")
    private String message;
    
    @Schema(description = "Created timestamp", accessMode = Schema.AccessMode.READ_ONLY)
    private String createdAt;
    
    @Schema(description = "Updated timestamp", accessMode = Schema.AccessMode.READ_ONLY)
    private String updatedAt;
}