package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.RoleDTO;
import org.example.service.RoleService;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/role")
@PreAuthorize("@authorizationService.checkAccess(T(org.example.entity.RoleType).ADMIN)")
public class RoleRestController {

    private final RoleService roleService;

    /**
     * Получение информации о роли
     *
     * @param id идентификатор роли
     * @return данные роли
     */
    @GetMapping("/{id}")
    public RoleDTO get(@PathVariable Long id) {
        return roleService.get(id);
    }

    /**
     * Получение страницы с ролями
     *
     * @param pageable разбиение на страницы
     * @return страницу с данными ролей
     */
    @GetMapping
    public Page<RoleDTO> getPage(@ParameterObject Pageable pageable) {
        return roleService.getPage(pageable);
    }

    /**
     * Сохранение роли (при создании не нужно указывать id, при обновлении - нужно)
     *
     * @param roleDTO данные сохраняемой роли
     * @return данные сохраненной роли
     */
    @PostMapping
    public RoleDTO save(@RequestBody RoleDTO roleDTO) {
        return roleService.save(roleDTO);
    }
}
