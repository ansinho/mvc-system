package com.anderson.mvc_system.modules.company.domain.repository;

import com.anderson.mvc_system.modules.company.domain.entity.Company;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface CompanyRepository {

    Company save(Company company);

    Optional<Company> findById(Long id);

    Optional<Company> findByCnpj(String cnpj);

    Page<Company> findAll(Pageable pageable);

    void delete(Company company);
}
