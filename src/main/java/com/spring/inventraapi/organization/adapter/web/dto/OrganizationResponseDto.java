package com.spring.inventraapi.organization.adapter.web.dto;

import lombok.Builder;

import java.time.Instant;
import java.util.UUID;

@Builder
public record OrganizationResponseDto(
        UUID id,
        String name,
        String cnpj,
        String email,
        String phone,
        AddressDto address,
        String logoUrl,
        String brandColor,
        Instant createdAt
) {
}
