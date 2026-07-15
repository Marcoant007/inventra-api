package com.spring.inventraapi.organization.adapter.web.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;

@Builder
public record CreateOrganizationRequestDto(
        @NotBlank String name,
        @NotBlank @Pattern(regexp = "\\d{14}", message = "cnpj must contain exactly 14 digits") String cnpj,
        @NotBlank @Email String email,
        String phone,
        @NotNull @Valid AddressDto address,
        String logoUrl,
        String brandColor
) {
}
