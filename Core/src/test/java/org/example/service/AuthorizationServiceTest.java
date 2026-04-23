package org.example.service;

import org.example.domain.RoleType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.BearerTokenAuthentication;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthorizationServiceTest {

    @InjectMocks
    private AuthorizationService authorizationService;

    @Mock
    private BearerTokenAuthentication bearerTokenAuthentication;

    @BeforeEach
    void setAuthentication() {
        SecurityContextHolder.getContext().setAuthentication(bearerTokenAuthentication);
        when(bearerTokenAuthentication.getTokenAttributes()).thenReturn(Map.of("roles", List.of(RoleType.ADMIN.name())));
    }

    @Test
    void checkAccess_returnTrue() {
        assertTrue(authorizationService.checkAccess(RoleType.ADMIN));
    }

    @Test
    void checkAccess_returnFalse() {
        assertFalse(authorizationService.checkAccess(RoleType.ORG_EDITOR));
    }

}
