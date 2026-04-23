package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.OrganizationDTO;
import org.example.domain.Organization;
import org.example.repository.OrganizationRepository;
import org.springframework.core.convert.ConversionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrganizationService {

    private final OrganizationRepository organizationRepository;
    private final ConversionService conversionService;
    private final NotificationService notificationService;

    /**
     * Получение DTO организации
     *
     * @param id идентификатор организации
     * @return DTO организации
     */
    public OrganizationDTO get(Long id) {
        final Organization organization = organizationRepository.findById(id).orElseThrow();
        return conversionService.convert(organization, OrganizationDTO.class);
    }

    /**
     * Получение страницы с DTO организаций
     *
     * @param pageable данные разбиения на страницы (номер страницы, кол-во элементов на странице и пр.)
     * @return страница с DTO организаций
     */
    public Page<OrganizationDTO> getPage(Pageable pageable) {
        return organizationRepository.findAll(pageable).map(organization -> conversionService.convert(organization, OrganizationDTO.class));
    }

    /**
     * Сохранение данных организации
     *
     * @param organizationDTO данные сохраняемой организации
     * @return DTO организации
     */
    public OrganizationDTO save(OrganizationDTO organizationDTO) {
        final Organization organization = organizationDTO.getId() != null
                ? organizationRepository.findById(organizationDTO.getId()).orElseThrow()
                : new Organization();
        organization.setParent(organizationDTO.getParentId() != null
                ? organizationRepository.findById(organizationDTO.getParentId()).orElseThrow()
                : null);
        organization.setFullName(organizationDTO.getFullName());
        organization.setShortName(organizationDTO.getShortName());
        organization.setPhone(organizationDTO.getPhone());
        organization.setEmail(organizationDTO.getEmail());
        organization.setInn(organizationDTO.getInn());
        organization.setKpp(organizationDTO.getKpp());
        organization.setOgrn(organizationDTO.getOgrn());
        organizationRepository.save(organization);
        if (organizationDTO.getId() == null) {
            notificationService.createAndSendNotification(NotificationService.NotificationType.NEW_ORGANIZATION);
        }
        return conversionService.convert(organization, OrganizationDTO.class);
    }
}
