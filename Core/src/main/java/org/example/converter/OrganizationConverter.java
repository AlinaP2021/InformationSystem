package org.example.converter;

import org.example.dto.OrganizationDTO;
import org.example.entity.Organization;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class OrganizationConverter implements Converter<Organization, OrganizationDTO> {

    @Override
    public OrganizationDTO convert(Organization source) {
        return OrganizationDTO.builder()
                .id(source.getId())
                .parentId(source.getParent() != null
                        ? source.getParent().getId()
                        : null)
                .fullName(source.getFullName())
                .shortName(source.getShortName())
                .phone(source.getPhone())
                .email(source.getEmail())
                .inn(source.getInn())
                .kpp(source.getKpp())
                .ogrn(source.getOgrn())
                .build();
    }
}
