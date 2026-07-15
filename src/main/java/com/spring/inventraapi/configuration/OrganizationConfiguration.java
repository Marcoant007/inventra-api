package com.spring.inventraapi.configuration;

import com.spring.inventraapi.organization.application.port.in.CreateOrganizationUseCase;
import com.spring.inventraapi.organization.application.port.out.SaveOrganizationPort;
import com.spring.inventraapi.organization.application.service.CreateOrganizationService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OrganizationConfiguration {

    @Bean
    public CreateOrganizationUseCase createOrganizationUseCase(SaveOrganizationPort saveOrganizationPort) {
        return new CreateOrganizationService(saveOrganizationPort);
    }
}
