package com.spring.inventraapi.configuration.adapter.security;

import com.spring.inventraapi.shared.application.port.out.AuthenticatedContext;
import org.springframework.stereotype.Component;

import java.util.UUID;

// Placeholder until the OAuth2 resource server adapter reads organizationId from the JWT.
@Component
public class DevAuthenticatedContextAdapter implements AuthenticatedContext {

    private static final UUID DEV_ORGANIZATION_ID = UUID.fromString("00000000-0000-0000-0000-000000000001");
    private static final String DEV_OPERATOR_ID = "dev-user";

    @Override
    public UUID organizationId() {
        return DEV_ORGANIZATION_ID;
    }

    @Override
    public String operatorId() {
        return DEV_OPERATOR_ID;
    }
}
