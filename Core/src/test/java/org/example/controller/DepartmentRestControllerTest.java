package org.example.controller;

import org.example.dto.DepartmentDTO;
import org.example.service.DepartmentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Pageable;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class DepartmentRestControllerTest {

    @Mock
    private DepartmentService departmentService;
    @InjectMocks
    private DepartmentRestController controller;

    @Mock
    private Pageable pageable;
    @Mock
    private DepartmentDTO departmentDTO;

    @Test
    void get_callService() {
        controller.get(1L);
        verify(departmentService).get(1L);
    }

    @Test
    void getPage_callService() {
        controller.getPage(pageable);
        verify(departmentService).getPage(pageable);
    }

    @Test
    void save_callService() {
        controller.save(departmentDTO);
        verify(departmentService).save(departmentDTO);
    }
}
