package com.spring.inventraapi.organization.domain;

import lombok.Builder;

@Builder
public record Address(
        String street,
        String number,
        String complement,
        String neighborhood,
        String city,
        String state,
        String zipCode
) {
}
