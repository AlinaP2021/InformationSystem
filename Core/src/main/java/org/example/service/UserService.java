package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.RoleDTO;
import org.example.dto.UserDTO;
import org.example.entity.User;
import org.example.repository.DepartmentRepository;
import org.example.repository.OrganizationRepository;
import org.example.repository.RoleRepository;
import org.example.repository.UserRepository;
import org.springframework.core.convert.ConversionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final OrganizationRepository organizationRepository;
    private final DepartmentRepository departmentRepository;
    private final RoleRepository roleRepository;
    private final ConversionService conversionService;
    private final PasswordEncoder passwordEncoder;

    /**
     * Получение DTO пользователя
     *
     * @param id идентификатор пользователя
     * @return DTO пользователя
     */
    public UserDTO get(Long id) {
        final User user = userRepository.findById(id).orElseThrow();
        return conversionService.convert(user, UserDTO.class);
    }

    /**
     * Получение страницы с DTO пользователей
     *
     * @param pageable данные разбиения на страницы (номер страницы, кол-во элементов на странице и пр.)
     * @return страница с DTO пользователей
     */
    public Page<UserDTO> getPage(Pageable pageable) {
        return userRepository.findAll(pageable)
                .map(user -> conversionService.convert(user, UserDTO.class));
    }

    /**
     * Сохранение данных пользователя
     *
     * @param userDTO данные сохраняемого пользователя
     * @return DTO пользователя
     */
    public UserDTO save(UserDTO userDTO) {
        final User user = userDTO.getId() != null
                ? userRepository.findById(userDTO.getId()).orElseThrow()
                : new User();
        user.setOrganization(userDTO.getOrganizationId() != null
                ? organizationRepository.findById(userDTO.getOrganizationId()).orElseThrow()
                : null);
        user.setDepartment(userDTO.getDepartmentId() != null
                ? departmentRepository.findById(userDTO.getDepartmentId()).orElseThrow()
                : null);
        user.setPosition(userDTO.getPosition());
        user.setLogin(userDTO.getLogin());
        user.setPassword(userDTO.getPassword() != null
                ? passwordEncoder.encode(userDTO.getPassword())
                : user.getPassword());
        user.setLastname(userDTO.getLastname());
        user.setFirstname(userDTO.getFirstname());
        user.setMiddlename(userDTO.getMiddlename());
        user.setPhoneInternal(userDTO.getPhoneInternal());
        user.setPhoneMobile(userDTO.getPhoneMobile());
        user.setEmail(userDTO.getEmail());
        user.setPhoto(userDTO.getPhoto());
        user.setActive(userDTO.isActive());
        final Set<Long> roleIds = userDTO.getRoles().stream().map(RoleDTO::getId).filter(Objects::nonNull).collect(Collectors.toSet());
        user.getRoles().removeIf(role -> !roleIds.contains(role.getId()));
        for (final Long id : roleIds) {
            if (user.getRoles().stream().noneMatch(role -> role.getId().equals(id))) {
                user.getRoles().add(roleRepository.findById(id).orElseThrow());
            }
        }
        userRepository.save(user);
        return conversionService.convert(user, UserDTO.class);
    }
}
