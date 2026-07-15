package com.spring.inventraapi.shared.application.port.out;

import java.util.UUID;

public interface AuthenticatedContext {

    UUID organizationId();

    String operatorId();
}
