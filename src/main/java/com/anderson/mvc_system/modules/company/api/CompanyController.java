package com.anderson.mvc_system.modules.company.api;

import com.anderson.mvc_system.modules.company.api.dto.CompanyResponse;
import com.anderson.mvc_system.modules.company.api.dto.CreateCompanyRequest;
import com.anderson.mvc_system.modules.company.api.dto.UpdateCompanyRequest;
import com.anderson.mvc_system.modules.company.application.service.CompanyService;
import com.anderson.mvc_system.modules.company.domain.entity.Company;
import com.anderson.mvc_system.modules.shared.dto.PageResponseDTO;
import com.anderson.mvc_system.modules.shared.valueobject.Address;
import jakarta.validation.Valid;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;

@RestController
@RequestMapping("/companies")
public class CompanyController {

        private final CompanyService service;

        public CompanyController(CompanyService service) {
                this.service = service;
        }

        @PostMapping
        public CompanyResponse create(
                        @Valid @RequestBody CreateCompanyRequest request) {

                Address address = new Address(
                                request.address().street(),
                                request.address().number(),
                                request.address().complement(),
                                request.address().city(),
                                request.address().state(),
                                request.address().zipCode());

                Company company = new Company(
                                request.name(),
                                request.cnpj(),
                                address

                );

                return CompanyResponse.fromEntity(service.create(company));
        }

        @GetMapping
        public PageResponseDTO<CompanyResponse> findAll(
                        @PageableDefault(page = 0, size = 10, sort = "name") Pageable pageable) {
                return PageResponseDTO.fromPage(
                                service.findAll(pageable),
                                CompanyResponse::fromEntity);
        }

        @GetMapping("/{id}")
        public CompanyResponse findById(
                        @PathVariable Long id) {
                Company company = service.findById(id);
                return CompanyResponse.fromEntity(company);
        }

        @PutMapping("/{id}")
        public CompanyResponse update(
                        @PathVariable Long id,
                        @RequestBody @Valid UpdateCompanyRequest request) {
                Address address = new Address(
                                request.address().street(),
                                request.address().number(),
                                request.address().complement(),
                                request.address().city(),
                                request.address().state(),
                                request.address().zipCode());

                Company updated = service.update(id, request.name(), address);
                return CompanyResponse.fromEntity(updated);
        }

        @DeleteMapping("/{id}")
        public void delete(@PathVariable Long id) {
                service.delete(id);
        }
}
