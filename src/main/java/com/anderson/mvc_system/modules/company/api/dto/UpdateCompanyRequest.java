package com.anderson.mvc_system.modules.company.api.dto;

import com.anderson.mvc_system.modules.shared.dto.AddressDTO;

public record UpdateCompanyRequest(

                String name,
                AddressDTO address) {
}