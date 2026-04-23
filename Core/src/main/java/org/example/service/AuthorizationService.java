package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.domain.RoleType;
import org.example.domain.User;
import org.example.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.BearerTokenAuthentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorizationService {

    private final UserRepository userRepository;

    /**
     * Метод получения текущего пользователя
     *
     * @return пользователь
     */
    public User getAuthUser() {
        final Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String principalName = "";
        if (authentication instanceof BearerTokenAuthentication bearerTokenAuthentication) {
            principalName = bearerTokenAuthentication.getName();
        }
        return userRepository.findByLogin(principalName).orElse(null);
    }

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
