package org.example.converter;

import lombok.RequiredArgsConstructor;
import org.example.dto.UserDTO;
import org.example.domain.User;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class UserConverter implements Converter<User, UserDTO> {

    private final RoleConverter roleConverter;

    @Override
    public UserDTO convert(User source) {
        return UserDTO.builder()
                .id(source.getId())
                .organizationId(source.getOrganization() != null
                        ? source.getOrganization().getId()
                        : null)
                .departmentId(source.getDepartment() != null
                        ? source.getDepartment().getId()
                        : null)
                .position(source.getPosition())
                .login(source.getLogin())
                .lastname(source.getLastname())
                .firstname(source.getFirstname())
                .middlename(source.getMiddlename())
                .phoneInternal(source.getPhoneInternal())
                .phoneMobile(source.getPhoneMobile())
                .email(source.getEmail())
                .active(source.isActive())
                .photo(source.getPhoto())
                .roles(source.getRoles().stream()
                        .map(roleConverter::convert)
                        .collect(Collectors.toSet()))
                .build();
    }
}
