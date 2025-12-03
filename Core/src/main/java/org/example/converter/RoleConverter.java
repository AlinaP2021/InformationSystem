package org.example.converter;

import org.example.dto.RoleDTO;
import org.example.entity.Role;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class RoleConverter implements Converter<Role, RoleDTO> {
    @Override
    public RoleDTO convert(Role source) {
        return RoleDTO.builder()
                .id(source.getId())
                .name(source.getName())
                .type(source.getType())
                .description(source.getDescription())
                .enabled(source.isEnabled())
                .build();
    }
}
