package com.spring.inventraapi.organization.application.port.out;

import com.spring.inventraapi.organization.domain.Organization;

public interface SaveOrganizationPort {

    Organization save(Organization organization);
}
