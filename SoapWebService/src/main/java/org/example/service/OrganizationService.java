package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.CreateOrganizationRequest;
import org.example.GetOrganizationRequest;
import org.example.OrganizationResponse;
import org.example.OrganizationsResponse;
import org.example.UpdateOrganizationRequest;
import org.example.converter.OrganizationConverter;
import org.example.domain.Organization;
import org.example.repository.OrganizationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrganizationService {

    private final OrganizationRepository organizationRepository;
    private final OrganizationConverter organizationConverter;

    /**
     * Создание новой организации
     *
     * @param request данные сохраняемой организации
     * @return ответ с данными сохраненной организации
     */
    public OrganizationResponse create(CreateOrganizationRequest request) {
        final Organization organization = new Organization();
        organization.setParent(request.getParent() != 0
                ? organizationRepository.findById(request.getParent()).orElseThrow()
                : null);
        organization.setFullName(request.getFullName());
        organization.setShortName(request.getShortName());
        organization.setPhone(request.getPhone());
        organization.setEmail(request.getEmail());
        organization.setInn(request.getInn());
        organization.setKpp(request.getKpp());
        organization.setOgrn(request.getOgrn());
        organizationRepository.save(organization);
        return organizationConverter.convert(organization);
    }

    /**
     * Обновление организации
     *
     * @param request данные сохраняемой организации
     * @return ответ с данными сохраненной организации
     */
    public OrganizationResponse update(UpdateOrganizationRequest request) {
        final Organization organization = organizationRepository.findById(request.getId()).orElseThrow();
        organization.setParent(request.getParent() != 0
                ? organizationRepository.findById(request.getParent()).orElseThrow()
                : null);
        organization.setFullName(request.getFullName());
        organization.setShortName(request.getShortName());
        organization.setPhone(request.getPhone());
        organization.setEmail(request.getEmail());
        organization.setInn(request.getInn());
        organization.setKpp(request.getKpp());
        organization.setOgrn(request.getOgrn());
        organizationRepository.save(organization);
        return organizationConverter.convert(organization);
    }

    public OrganizationResponse get(GetOrganizationRequest data) {
        final Organization organization = organizationRepository.findById(data.getId()).orElseThrow();
        return organizationConverter.convert(organization);
    }

    public OrganizationsResponse getAll() {
        final List<OrganizationResponse> organizationResponseList = organizationRepository.findAll()
                .stream()
                .map(organizationConverter::convert)
                .toList();
        final OrganizationsResponse response = new OrganizationsResponse();
        response.getOrganizationResponse().addAll(organizationResponseList);
        return response;
    }
}
