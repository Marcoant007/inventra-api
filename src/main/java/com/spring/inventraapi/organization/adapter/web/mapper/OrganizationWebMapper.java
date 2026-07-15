package com.spring.inventraapi.organization.adapter.web.mapper;

import com.spring.inventraapi.organization.adapter.web.dto.AddressDto;
import com.spring.inventraapi.organization.adapter.web.dto.CreateOrganizationRequestDto;
import com.spring.inventraapi.organization.adapter.web.dto.OrganizationResponseDto;
import com.spring.inventraapi.organization.application.port.in.CreateOrganizationCommand;
import com.spring.inventraapi.organization.domain.Address;
import com.spring.inventraapi.organization.domain.Organization;
import org.springframework.stereotype.Component;

@Component
public class OrganizationWebMapper {

    public CreateOrganizationCommand toCommand(CreateOrganizationRequestDto requestDto) {
        return new CreateOrganizationCommand(
                requestDto.name(),
                requestDto.cnpj(),
                requestDto.email(),
                requestDto.phone(),
                toAddress(requestDto.address()),
                requestDto.logoUrl(),
                requestDto.brandColor()
        );
    }

    public OrganizationResponseDto toResponse(Organization organization) {
        return OrganizationResponseDto.builder()
                .id(organization.id())
                .name(organization.name())
                .cnpj(organization.cnpj())
                .email(organization.email())
                .phone(organization.phone())
                .address(toAddressDto(organization.address()))
                .logoUrl(organization.logoUrl())
                .brandColor(organization.brandColor())
                .createdAt(organization.createdAt())
                .build();
    }

    private Address toAddress(AddressDto dto) {
        return Address.builder()
                .street(dto.street())
                .number(dto.number())
                .complement(dto.complement())
                .neighborhood(dto.neighborhood())
                .city(dto.city())
                .state(dto.state())
                .zipCode(dto.zipCode())
                .build();
    }

    private AddressDto toAddressDto(Address address) {
        return AddressDto.builder()
                .street(address.street())
                .number(address.number())
                .complement(address.complement())
                .neighborhood(address.neighborhood())
                .city(address.city())
                .state(address.state())
                .zipCode(address.zipCode())
                .build();
    }
}
