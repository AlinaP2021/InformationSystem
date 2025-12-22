package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.CountryDTO;
import org.example.service.NsiService;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/nsi")
@PreAuthorize("@authorizationService.checkAccess(T(org.example.entity.RoleType).ADMIN)")
public class NsiRestController {

    private final NsiService nsiService;

    /**
     * Получение страницы со странами
     *
     * @param pageable разбиение на страницы
     * @return страницу с данными стран
     */
    @GetMapping("/countries")
    public Page<CountryDTO> getCountries(@ParameterObject Pageable pageable) {
        return nsiService.getCountries(pageable);
    }
}
