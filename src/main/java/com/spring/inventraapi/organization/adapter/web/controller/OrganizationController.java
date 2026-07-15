package com.spring.inventraapi.organization.adapter.web.controller;

import com.spring.inventraapi.organization.adapter.web.dto.CreateOrganizationRequestDto;
import com.spring.inventraapi.organization.adapter.web.dto.OrganizationResponseDto;
import com.spring.inventraapi.organization.adapter.web.mapper.OrganizationWebMapper;
import com.spring.inventraapi.organization.application.port.in.CreateOrganizationUseCase;
import com.spring.inventraapi.organization.domain.Organization;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/api/v1/organizations")
public class OrganizationController {

    private final CreateOrganizationUseCase createOrganizationUseCase;
    private final OrganizationWebMapper organizationWebMapper;

    public OrganizationController(CreateOrganizationUseCase createOrganizationUseCase, OrganizationWebMapper organizationWebMapper) {
        this.createOrganizationUseCase = createOrganizationUseCase;
        this.organizationWebMapper = organizationWebMapper;
    }

    @PostMapping
    public ResponseEntity<OrganizationResponseDto> create(@Valid @RequestBody CreateOrganizationRequestDto requestDto,
                                                          UriComponentsBuilder uriComponentsBuilder) {
        Organization organization = createOrganizationUseCase.createOrganization(organizationWebMapper.toCommand(requestDto));
        OrganizationResponseDto response = organizationWebMapper.toResponse(organization);
        var location = uriComponentsBuilder.path("/api/v1/organizations/{id}").buildAndExpand(response.id()).toUri();
        return ResponseEntity.created(location).body(response);
    }
}
