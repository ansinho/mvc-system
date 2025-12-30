package com.anderson.mvc_system.modules.company.api.dto;

import com.anderson.mvc_system.modules.shared.dto.AddressDTO;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.br.CNPJ;
import jakarta.validation.constraints.NotNull;

public record CreateCompanyRequest(
                @NotBlank(message = "O nome é obrigatório") @CNPJ(message = "CNPJ inválido") String name,
                @NotBlank(message = "O CNPJ é obrigatório") String cnpj,
                @NotNull AddressDTO address) {
}
