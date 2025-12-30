package com.anderson.mvc_system.modules.company.infrastructure.repository;

import com.anderson.mvc_system.modules.company.domain.entity.Company;
import com.anderson.mvc_system.modules.company.domain.repository.CompanyRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyJpaRepository extends JpaRepository<Company, Long>, CompanyRepository {

    Page<Company> findAll(Pageable pageable);

}
