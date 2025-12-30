package com.anderson.mvc_system.modules.company.api.dto;

import com.anderson.mvc_system.modules.company.domain.entity.Company;
import com.anderson.mvc_system.modules.shared.valueobject.Address;

public record CompanyResponse(Long id, String name, String cnpj, Address address) {

    public static CompanyResponse fromEntity(Company entity) {
        return new CompanyResponse(entity.getId(), entity.getName(), entity.getCnpj(), entity.getAddress());
    }
}
