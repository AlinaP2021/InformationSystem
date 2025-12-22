package org.example.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CountryDTO {
    private String code;
    private String shortName;
    private String fullName;
}
