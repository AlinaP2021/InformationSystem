package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.RoleDTO;
import org.example.domain.Role;
import org.example.repository.RoleRepository;
import org.springframework.core.convert.ConversionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoleService {

    private final RoleRepository roleRepository;
    private final ConversionService conversionService;

    /**
     * Получение DTO роли
     *
     * @param id идентификатор роли
     * @return DTO роли
     */
    public RoleDTO get(Long id) {
        final Role role = roleRepository.findById(id).orElseThrow();
        return conversionService.convert(role, RoleDTO.class);
    }

    /**
     * Получение страницы с DTO ролей
     *
     * @param pageable данные разбиения на страницы (номер страницы, кол-во элементов на странице и пр.)
     * @return страница с DTO ролей
     */
    public Page<RoleDTO> getPage(Pageable pageable) {
        return roleRepository.findAll(pageable).map(role -> conversionService.convert(role, RoleDTO.class));
    }

    /**
     * Сохранение данных роли
     *
     * @param roleDTO данные сохраняемой роли
     * @return DTO роли
     */
    public RoleDTO save(RoleDTO roleDTO) {
        final Role role = roleDTO.getId() != null
                ? roleRepository.findById(roleDTO.getId()).orElseThrow()
                : new Role();
        role.setType(roleDTO.getType());
        role.setName(roleDTO.getName());
        role.setDescription(roleDTO.getDescription());
        role.setEnabled(roleDTO.isEnabled());
        roleRepository.save(role);
        return conversionService.convert(role, RoleDTO.class);
    }
}
