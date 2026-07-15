package com.spring.inventraapi.organization.adapter.persistence.repository;

import com.spring.inventraapi.organization.adapter.persistence.entity.OrganizationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OrganizationRepository extends JpaRepository<OrganizationEntity, UUID> {
}
