package org.example.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class DepartmentDTO {
    private Long id;
    private Long parentId;
    private Long organizationId;
    private String name;
}
