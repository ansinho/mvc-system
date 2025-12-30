package com.anderson.mvc_system.modules.shared.dto;

import jakarta.validation.constraints.NotBlank;

public record AddressDTO(
        @NotBlank(message = "A rua é obrigatória")
        String street,

        @NotBlank(message = "O número é obrigatório")
        String number,

        String complement,

        @NotBlank(message = "A cidade é obrigatória")
        String city,

        @NotBlank(message = "O estado é obrigatório")
        String state,

        @NotBlank(message = "O cep é obrigatório")
        String zipCode
) {
}
