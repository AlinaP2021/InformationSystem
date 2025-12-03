package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.DepartmentDTO;
import org.example.entity.Department;
import org.example.repository.DepartmentRepository;
import org.example.repository.OrganizationRepository;
import org.springframework.core.convert.ConversionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final OrganizationRepository organizationRepository;
    private final ConversionService conversionService;

    /**
     * Получение DTO отдела
     *
     * @param id идентификатор отдела
     * @return DTO отдела
     */
    public DepartmentDTO get(Long id) {
        final Department department = departmentRepository.findById(id).orElseThrow();
        return conversionService.convert(department, DepartmentDTO.class);
    }

    /**
     * Получение страницы с DTO отделов
     *
     * @param pageable данные разбиения на страницы (номер страницы, кол-во элементов на странице и пр.)
     * @return страница с DTO отделов
     */
    public Page<DepartmentDTO> getPage(Pageable pageable) {
        return departmentRepository.findAll(pageable)
                .map(department -> conversionService.convert(department, DepartmentDTO.class));
    }

    /**
     * Сохранение данных отдела
     *
     * @param departmentDTO данные сохраняемого отдела
     * @return DTO отдела
     */
    public DepartmentDTO save(DepartmentDTO departmentDTO) {
        final Department department = departmentDTO.getId() != null
                ? departmentRepository.findById(departmentDTO.getId()).orElseThrow()
                : new Department();
        department.setOrganization(organizationRepository.findById(departmentDTO.getOrganizationId()).orElseThrow());
        department.setParent(departmentDTO.getParentId() != null
                ? departmentRepository.findById(departmentDTO.getParentId()).orElseThrow()
                : null);
        department.setName(departmentDTO.getName());
        departmentRepository.save(department);
        return conversionService.convert(department, DepartmentDTO.class);
    }
}
