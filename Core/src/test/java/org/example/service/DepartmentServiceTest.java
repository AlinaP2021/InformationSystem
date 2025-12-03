package org.example.service;

import org.example.converter.DepartmentConverter;
import org.example.dto.DepartmentDTO;
import org.example.entity.Department;
import org.example.entity.Organization;
import org.example.repository.DepartmentRepository;
import org.example.repository.OrganizationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.convert.support.GenericConversionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DepartmentServiceTest {

    @Mock
    private DepartmentRepository departmentRepository;
    @Mock
    private OrganizationRepository organizationRepository;

    private DepartmentService departmentService;

    @Mock
    private Department department;
    @Mock
    private DepartmentDTO departmentDTO;
    @Mock
    private Organization organization;
    @Mock
    private Pageable pageable;

    @BeforeEach
    void setUp() {
        final GenericConversionService conversionService = new GenericConversionService();
        conversionService.addConverter(new DepartmentConverter());
        departmentService = new DepartmentService(
                departmentRepository,
                organizationRepository,
                conversionService);
    }

    @Test
    void get_returnDTO() {
        when(departmentRepository.findById(1L)).thenReturn(Optional.of(department));
        when(department.getName()).thenReturn("Department name");

        final DepartmentDTO result = departmentService.get(1L);
        assertNotNull(result);
        assertEquals("Department name", result.getName());
    }

    @Test
    void get_throwException_whenNotFound() {
        when(departmentRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(Exception.class, () -> departmentService.get(1L));
    }

    @Test
    void getPage_returnPageWithData() {
        when(departmentRepository.findAll(pageable)).thenReturn(new PageImpl<>(List.of(department)));
        when(department.getName()).thenReturn("Department name");

        final Page<DepartmentDTO> result = departmentService.getPage(pageable);
        assertEquals(1, result.getTotalElements());
        assertEquals("Department name", result.getContent().get(0).getName());
    }

    @Test
    void getPage_returnEmptyPage() {
        when(departmentRepository.findAll(pageable)).thenReturn(new PageImpl<>(List.of()));

        final Page<DepartmentDTO> result = departmentService.getPage(pageable);
        assertEquals(0, result.getTotalElements());
    }

    @Test
    void save_returnDTO_whenCreating() {
        when(departmentDTO.getId()).thenReturn(null);
        when(departmentDTO.getName()).thenReturn("Name");
        when(departmentDTO.getOrganizationId()).thenReturn(100L);
        when(departmentDTO.getParentId()).thenReturn(null);
        when(organizationRepository.findById(100L)).thenReturn(Optional.of(organization));
        when(organization.getId()).thenReturn(100L);

        final DepartmentDTO result = departmentService.save(departmentDTO);
        verify(departmentRepository).save(any(Department.class));
        assertNotNull(result);
        assertEquals("Name", result.getName());
        assertEquals(100L, result.getOrganizationId());
    }

    @Test
    void save_returnDTO_whenUpdating() {
        when(departmentDTO.getId()).thenReturn(1L);
        when(departmentDTO.getName()).thenReturn("Name");
        when(departmentDTO.getOrganizationId()).thenReturn(100L);
        when(departmentDTO.getParentId()).thenReturn(null);
        when(departmentRepository.findById(1L)).thenReturn(Optional.of(department));
        when(organizationRepository.findById(100L)).thenReturn(Optional.of(organization));
        when(department.getName()).thenReturn("Name");
        when(department.getOrganization()).thenReturn(organization);
        when(organization.getId()).thenReturn(100L);

        final DepartmentDTO result = departmentService.save(departmentDTO);
        verify(departmentRepository).save(department);
        assertNotNull(result);
        assertEquals("Name", result.getName());
        assertEquals(100L, result.getOrganizationId());
    }

}
