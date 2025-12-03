package org.example.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class OrganizationDTO {
    private Long id;
    private Long parentId;
    private String fullName;
    private String shortName;
    private String phone;
    private String email;
    private String inn;
    private String kpp;
    private String ogrn;
}
