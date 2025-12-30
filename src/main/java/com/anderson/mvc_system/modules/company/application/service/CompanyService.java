package com.anderson.mvc_system.modules.company.application.service;

import com.anderson.mvc_system.modules.company.domain.entity.Company;
import com.anderson.mvc_system.modules.company.domain.repository.CompanyRepository;
import com.anderson.mvc_system.modules.shared.exceptions.BusinessException;
import com.anderson.mvc_system.modules.shared.exceptions.ResourceNotFoundException;
import com.anderson.mvc_system.modules.shared.valueobject.Address;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CompanyService {

    private final CompanyRepository repository;

    public CompanyService(CompanyRepository repository) {
        this.repository = repository;
    }

    public Company create(Company request) {
        repository.findByCnpj(request.getCnpj())
                .ifPresent(company -> {
                    throw new BusinessException("Já existe uma empresa cadastrada com o CNPJ informado");
                });

        return repository.save(request);
    }

    public Page<Company> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Company findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empresa não encontrada", id));
    }

    public Company update(Long id, String name, Address address) {
        Company company = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empresa não encontrada", id));

        company.update(name, address);
        return repository.save(company);
    }

    public void delete(Long id) {
        Company company = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empresa não encontrada", id));
        ;

        repository.delete(company);
    }

}
