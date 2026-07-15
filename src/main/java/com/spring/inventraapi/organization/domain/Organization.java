package com.spring.inventraapi.organization.domain;

import lombok.Builder;

import java.time.Instant;
import java.util.UUID;

@Builder
public record Organization(
        UUID id,
        String name,
        String cnpj,
        String email,
        String phone,
        Address address,
        String logoUrl,
        String brandColor,
        Instant createdAt
) {
}
