package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.OrganizationDTO;
import org.example.service.OrganizationService;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/organization")
@PreAuthorize("@authorizationService.checkAccess(T(org.example.domain.RoleType).ADMIN) "
        + "|| @authorizationService.checkAccess(T(org.example.domain.RoleType).ORG_EDITOR)")
public class OrganizationRestController {

    private final OrganizationService organizationService;

    /**
     * Получение информации об организации
     *
     * @param id идентификатор организации
     * @return данные организации
     */
    @GetMapping("/{id}")
    public OrganizationDTO get(@PathVariable Long id) {
        return organizationService.get(id);
    }

    /**
     * Получение страницы с организациями
     *
     * @param pageable разбиение на страницы
     * @return страницу с данными организаций
     */
    @GetMapping
    public Page<OrganizationDTO> getPage(@ParameterObject Pageable pageable) {
        return organizationService.getPage(pageable);
    }

    /**
     * Сохранение организации (при создании не нужно указывать id, при обновлении - нужно)
     *
     * @param organizationDTO данные сохраняемой организации
     * @return данные сохраненной организации
     */
    @PostMapping
    public OrganizationDTO save(@RequestBody OrganizationDTO organizationDTO) {
        return organizationService.save(organizationDTO);
    }
}
