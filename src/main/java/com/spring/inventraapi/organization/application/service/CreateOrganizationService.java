package com.spring.inventraapi.organization.application.service;

import com.spring.inventraapi.organization.application.port.in.CreateOrganizationCommand;
import com.spring.inventraapi.organization.application.port.in.CreateOrganizationUseCase;
import com.spring.inventraapi.organization.application.port.out.SaveOrganizationPort;
import com.spring.inventraapi.organization.domain.Organization;
import lombok.NonNull;

import java.time.Instant;
import java.util.UUID;

public class CreateOrganizationService implements CreateOrganizationUseCase {

    private final SaveOrganizationPort saveOrganizationPort;

    public CreateOrganizationService(SaveOrganizationPort saveOrganizationPort) {
        this.saveOrganizationPort = saveOrganizationPort;
    }

    @Override
    public Organization createOrganization(@NonNull CreateOrganizationCommand command) {
        Organization organization = Organization.builder()
                .id(UUID.randomUUID())
                .name(command.name())
                .cnpj(command.cnpj())
                .email(command.email())
                .phone(command.phone())
                .address(command.address())
                .logoUrl(command.logoUrl())
                .brandColor(command.brandColor())
                .createdAt(Instant.now())
                .build();
        return  saveOrganizationPort.save(organization);
    }
}
