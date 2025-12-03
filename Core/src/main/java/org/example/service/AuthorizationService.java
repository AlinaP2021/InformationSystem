package org.example.service;

import org.example.entity.RoleType;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.BearerTokenAuthentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorizationService {

    /**
     * Метод проверки наличия у аутентифицированного пользователя роли переданного типа
     *
     * @param roleType тип роли доступа
     * @return true - если есть роль, false - если нет
     */
    public boolean checkAccess(RoleType roleType) {
        final Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication instanceof BearerTokenAuthentication bearerTokenAuthentication) {
            final List<String> roleCodes = (List<String>) bearerTokenAuthentication.getTokenAttributes().get("roles");
            return roleCodes.contains(roleType.name());
        }
        return false;
    }
}
