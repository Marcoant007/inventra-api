package com.spring.inventraapi.organization.adapter.persistence.adapter;

import com.spring.inventraapi.organization.adapter.persistence.entity.OrganizationEntity;
import com.spring.inventraapi.organization.adapter.persistence.mapper.OrganizationEntityMapper;
import com.spring.inventraapi.organization.adapter.persistence.repository.OrganizationRepository;
import com.spring.inventraapi.organization.application.port.out.SaveOrganizationPort;
import com.spring.inventraapi.organization.domain.Organization;
import com.spring.inventraapi.shared.domain.error.ConflictException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Repository;

@Repository
public class OrganizationPersistenceAdapter implements SaveOrganizationPort {

    private final OrganizationRepository repository;
    private final OrganizationEntityMapper mapper;

    public OrganizationPersistenceAdapter(OrganizationRepository repository, OrganizationEntityMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Organization save(Organization organization) {
        try {
            OrganizationEntity saved = repository.save(mapper.toEntity(organization));
            return mapper.toDomain(saved);
        } catch (DataIntegrityViolationException e) {
            throw new ConflictException("Organization CNPJ already exists: " + organization.cnpj());
        }
    }
}
