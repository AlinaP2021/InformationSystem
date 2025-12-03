package org.example.converter;

import org.example.dto.DepartmentDTO;
import org.example.entity.Department;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class DepartmentConverter implements Converter<Department, DepartmentDTO> {
    @Override
    public DepartmentDTO convert(Department source) {
        return DepartmentDTO.builder()
                .id(source.getId())
                .organizationId(source.getOrganization() != null
                        ? source.getOrganization().getId()
                        : null)
                .parentId(source.getParent() != null
                        ? source.getParent().getId()
                        : null)
                .name(source.getName())
                .build();
    }
}
