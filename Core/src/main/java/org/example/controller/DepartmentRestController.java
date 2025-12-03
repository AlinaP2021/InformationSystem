package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.DepartmentDTO;
import org.example.service.DepartmentService;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/department")
@PreAuthorize("@authorizationService.checkAccess(T(org.example.entity.RoleType).ADMIN) "
        + "|| @authorizationService.checkAccess(T(org.example.entity.RoleType).ORG_EDITOR)")
public class DepartmentRestController {

    private final DepartmentService departmentService;

    /**
     * Получение информации об отделах
     *
     * @param id идентификатор отдела
     * @return данные отдела
     */
    @GetMapping("/{id}")
    public DepartmentDTO get(@PathVariable Long id) {
        return departmentService.get(id);
    }

    /**
     * Получение страницы с отделами
     *
     * @param pageable разбиение на страницы
     * @return страницу с данными отделов
     */
    @GetMapping
    public Page<DepartmentDTO> getPage(@ParameterObject Pageable pageable) {
        return departmentService.getPage(pageable);
    }

    /**
     * Сохранение отдела (при создании не нужно указывать id, при обновлении - нужно)
     *
     * @param departmentDTO данные сохраняемого отдела
     * @return данные сохраненного отдела
     */
    @PostMapping
    public DepartmentDTO save(@RequestBody DepartmentDTO departmentDTO) {
        return departmentService.save(departmentDTO);
    }
}
