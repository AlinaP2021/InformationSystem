package org.example.converter;

import org.example.OrganizationResponse;
import org.example.domain.Organization;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class OrganizationConverter implements Converter<Organization, OrganizationResponse> {
    @Override
    public OrganizationResponse convert(Organization source) {
        final OrganizationResponse result = new OrganizationResponse();
        result.setId(source.getId());
        result.setParent(source.getParent() != null ? source.getParent().getId() : 0);
        result.setFullName(source.getFullName());
        result.setShortName(source.getShortName());
        result.setPhone(source.getPhone());
        result.setEmail(source.getEmail());
        result.setInn(source.getInn());
        result.setKpp(source.getKpp());
        result.setOgrn(source.getOgrn());
        return result;
    }
}
