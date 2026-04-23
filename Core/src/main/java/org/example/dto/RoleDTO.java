package org.example.dto;

import lombok.Builder;
import lombok.Getter;
import org.example.domain.RoleType;

@Getter
@Builder
public class RoleDTO {
    private Long id;
    private String name;
    private RoleType type;
    private String description;
    private boolean enabled;
}
