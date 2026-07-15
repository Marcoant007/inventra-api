package com.spring.inventraapi.organization.application.port.in;

import com.spring.inventraapi.organization.domain.Address;

public record CreateOrganizationCommand(
        String name,
        String cnpj,
        String email,
        String phone,
        Address address,
        String logoUrl,
        String brandColor
) {
}
