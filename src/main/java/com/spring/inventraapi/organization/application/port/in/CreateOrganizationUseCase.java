package com.spring.inventraapi.organization.application.port.in;

import com.spring.inventraapi.organization.domain.Organization;

public interface CreateOrganizationUseCase {

    Organization createOrganization(CreateOrganizationCommand command);
}
