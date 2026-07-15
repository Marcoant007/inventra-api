package com.spring.inventraapi.organization.adapter.persistence.mapper;

import com.spring.inventraapi.organization.adapter.persistence.entity.AddressEmbeddable;
import com.spring.inventraapi.organization.adapter.persistence.entity.OrganizationEntity;
import com.spring.inventraapi.organization.domain.Address;
import com.spring.inventraapi.organization.domain.Organization;
import org.springframework.stereotype.Component;

@Component
public class OrganizationEntityMapper {

    public OrganizationEntity toEntity(Organization organization) {
        OrganizationEntity entity = new OrganizationEntity();
        entity.setId(organization.id());
        entity.setName(organization.name());
        entity.setCnpj(organization.cnpj());
        entity.setEmail(organization.email());
        entity.setPhone(organization.phone());
        entity.setAddress(toAddressEmbeddable(organization.address()));
        entity.setLogoUrl(organization.logoUrl());
        entity.setBrandColor(organization.brandColor());
        entity.setCreatedAt(organization.createdAt());
        return entity;
    }

    public Organization toDomain(OrganizationEntity entity) {
        return Organization.builder()
                .id(entity.getId())
                .name(entity.getName())
                .cnpj(entity.getCnpj())
                .email(entity.getEmail())
                .phone(entity.getPhone())
                .address(toAddress(entity.getAddress()))
                .logoUrl(entity.getLogoUrl())
                .brandColor(entity.getBrandColor())
                .createdAt(entity.getCreatedAt())
                .build();
    }

    private AddressEmbeddable toAddressEmbeddable(Address address) {
        AddressEmbeddable embeddable = new AddressEmbeddable();
        embeddable.setStreet(address.street());
        embeddable.setNumber(address.number());
        embeddable.setComplement(address.complement());
        embeddable.setNeighborhood(address.neighborhood());
        embeddable.setCity(address.city());
        embeddable.setState(address.state());
        embeddable.setZipCode(address.zipCode());
        return embeddable;
    }

    private Address toAddress(AddressEmbeddable embeddable) {
        return Address.builder()
                .street(embeddable.getStreet())
                .number(embeddable.getNumber())
                .complement(embeddable.getComplement())
                .neighborhood(embeddable.getNeighborhood())
                .city(embeddable.getCity())
                .state(embeddable.getState())
                .zipCode(embeddable.getZipCode())
                .build();
    }
}
