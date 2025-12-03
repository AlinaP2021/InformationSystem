package org.example.dto;

import lombok.Builder;
import lombok.Getter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Builder
public class UserDTO {
    private Long id;
    private Long organizationId;
    private Long departmentId;
    private String position;
    private String login;
    private String password;
    private String lastname;
    private String firstname;
    private String middlename;
    private String phoneInternal;
    private String phoneMobile;
    private String email;
    private boolean active;
    private byte[] photo;
    @Builder.Default
    private Set<RoleDTO> roles = new HashSet<>();
}
