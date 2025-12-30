package com.anderson.mvc_system.modules.company.domain.entity;

import com.anderson.mvc_system.modules.shared.valueobject.Address;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_company")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String cnpj;

    @Embedded
    private Address address;

    public Company(String name, String cnpj, Address address) {
        this.name = name;
        this.cnpj = cnpj;
        this.address = address;
    }

    public void update(String name, Address address) {
        this.name = name;
        this.address = address;
    }
}
