package org.example.endpoint;

import lombok.RequiredArgsConstructor;
import org.example.CreateOrganizationRequest;
import org.example.GetOrganizationRequest;
import org.example.OrganizationResponse;
import org.example.OrganizationsResponse;
import org.example.UpdateOrganizationRequest;
import org.example.service.OrganizationService;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
@RequiredArgsConstructor
public class OrganizationEndpoint {

    private static final String NAMESPACE_URI = "http://example.org/";

    private final OrganizationService organizationService;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "CreateOrganizationRequest")
    @ResponsePayload
    public OrganizationResponse create(@RequestPayload CreateOrganizationRequest request) {
        return organizationService.create(request);
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "UpdateOrganizationRequest")
    @ResponsePayload
    public OrganizationResponse update(@RequestPayload UpdateOrganizationRequest request) {
        return organizationService.update(request);
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "GetOrganizationRequest")
    @ResponsePayload
    public OrganizationResponse get(@RequestPayload GetOrganizationRequest request) {
        return organizationService.get(request);
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "GetOrganizationsRequest")
    @ResponsePayload
    public OrganizationsResponse getAll() {
        return organizationService.getAll();
    }
}
