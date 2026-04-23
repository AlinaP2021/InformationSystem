package org.example.service;

import org.example.converter.AuthorizationConverter;
import org.example.domain.Authorization;
import org.example.repository.AuthorizationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.OAuth2AccessToken;
import org.springframework.security.oauth2.core.OAuth2RefreshToken;
import org.springframework.security.oauth2.core.endpoint.OAuth2ParameterNames;
import org.springframework.security.oauth2.server.authorization.OAuth2Authorization;
import org.springframework.security.oauth2.server.authorization.OAuth2AuthorizationCode;
import org.springframework.security.oauth2.server.authorization.OAuth2TokenType;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;

import java.time.Instant;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AuthorizationServiceTest {

    private static final String ID = "id";
    private static final String CLIENT_ID = "client";
    private static final String USERNAME = "username";
    private static final String STATE = "state";
    private static final String AUTHORIZATION_CODE = "authorization code";
    private static final String ACCESS_TOKEN = "access token";
    private static final String REFRESH_TOKEN = "refresh token";

    @Mock
    private AuthorizationRepository authorizationRepository;
    @Mock
    private RegisteredClientRepository registeredClientRepository;

    private AuthorizationService authorizationService;

    @Mock
    private Authorization authorization;
    @Mock
    private OAuth2Authorization oAuth2Authorization;
    @Mock
    private OAuth2Authorization.Token<OAuth2AuthorizationCode> authorizationCodeWithMetadata;
    @Mock
    private OAuth2Authorization.Token<OAuth2AccessToken> accessTokenWithMetadata;
    @Mock
    private OAuth2Authorization.Token<OAuth2RefreshToken> refreshTokenWithMetadata;
    @Mock
    private OAuth2AuthorizationCode authorizationCode;
    @Mock
    private OAuth2AccessToken accessToken;
    @Mock
    private OAuth2RefreshToken refreshToken;
    @Mock
    private RegisteredClient registeredClient;
    @Captor
    private ArgumentCaptor<Authorization> authorizationCaptor;

    @BeforeEach
    void setUp() {
        final AuthorizationConverter authorizationConverter = new AuthorizationConverter(registeredClientRepository);
        authorizationService = new AuthorizationService(authorizationRepository, authorizationConverter);
    }

    void mockOAuth2Authorization() {
        when(oAuth2Authorization.getId()).thenReturn(ID);
        lenient().when(oAuth2Authorization.getRegisteredClientId()).thenReturn(CLIENT_ID);
        lenient().when(oAuth2Authorization.getPrincipalName()).thenReturn(USERNAME);
        lenient().when(oAuth2Authorization.getAuthorizationGrantType()).thenReturn(AuthorizationGrantType.AUTHORIZATION_CODE);
        lenient().when(oAuth2Authorization.getToken(OAuth2AuthorizationCode.class)).thenReturn(authorizationCodeWithMetadata);
        lenient().when(oAuth2Authorization.getAccessToken()).thenReturn(accessTokenWithMetadata);
        lenient().when(oAuth2Authorization.getRefreshToken()).thenReturn(refreshTokenWithMetadata);
        lenient().when(oAuth2Authorization.getAttribute(OAuth2ParameterNames.STATE)).thenReturn(STATE);
        lenient().when(authorizationCodeWithMetadata.getToken()).thenReturn(authorizationCode);
        lenient().when(accessTokenWithMetadata.getToken()).thenReturn(accessToken);
        lenient().when(accessTokenWithMetadata.getMetadata()).thenReturn(Map.of("key", "value"));
        lenient().when(refreshTokenWithMetadata.getToken()).thenReturn(refreshToken);
        lenient().when(authorizationCode.getTokenValue()).thenReturn(AUTHORIZATION_CODE);
        lenient().when(accessToken.getTokenValue()).thenReturn(ACCESS_TOKEN);
        lenient().when(refreshToken.getTokenValue()).thenReturn(REFRESH_TOKEN);
    }

    @Test
    void save_convertAndSaveAuthorization() {
        mockOAuth2Authorization();

        authorizationService.save(oAuth2Authorization);
        verify(authorizationRepository).save(authorizationCaptor.capture());
        final Authorization savedAuthorization = authorizationCaptor.getValue();
        assertEquals(ID, savedAuthorization.getId());
        assertEquals(CLIENT_ID, savedAuthorization.getRegisteredClientId());
        assertEquals(USERNAME, savedAuthorization.getPrincipalName());
        assertEquals(AuthorizationGrantType.AUTHORIZATION_CODE.getValue(), savedAuthorization.getAuthorizationGrantType());
        assertEquals(STATE, savedAuthorization.getState());
        assertEquals(AUTHORIZATION_CODE, savedAuthorization.getAuthorizationCodeValue());
        assertEquals(ACCESS_TOKEN, savedAuthorization.getAccessTokenValue());
        assertTrue(savedAuthorization.getAccessTokenMetadata().contains("\"key\":\"value\""));
        assertEquals(REFRESH_TOKEN, savedAuthorization.getRefreshTokenValue());
    }

    @Test
    void save_convertAndSaveAuthorization_whenNullTokens() {
        when(oAuth2Authorization.getId()).thenReturn(ID);
        when(oAuth2Authorization.getRegisteredClientId()).thenReturn(CLIENT_ID);
        when(oAuth2Authorization.getPrincipalName()).thenReturn(USERNAME);
        when(oAuth2Authorization.getAuthorizationGrantType()).thenReturn(new AuthorizationGrantType("unknown grant type"));

        authorizationService.save(oAuth2Authorization);
        verify(authorizationRepository).save(authorizationCaptor.capture());
        final Authorization savedAuthorization = authorizationCaptor.getValue();
        assertEquals(ID, savedAuthorization.getId());
        assertEquals(CLIENT_ID, savedAuthorization.getRegisteredClientId());
        assertEquals(USERNAME, savedAuthorization.getPrincipalName());
        assertNull(savedAuthorization.getState());
        assertNull(savedAuthorization.getAuthorizationCodeValue());
        assertNull(savedAuthorization.getAccessTokenValue());
        assertNull(savedAuthorization.getRefreshTokenValue());
    }

    @Test
    void remove_deleteAuthorizationById() {
        mockOAuth2Authorization();
        authorizationService.remove(oAuth2Authorization);
        verify(authorizationRepository).deleteById(ID);
    }

    void mockAuthorization() {
        when(authorization.getId()).thenReturn(ID);
        when(authorization.getRegisteredClientId()).thenReturn(CLIENT_ID);
        when(authorization.getPrincipalName()).thenReturn(USERNAME);
        when(authorization.getAuthorizationGrantType()).thenReturn(AuthorizationGrantType.AUTHORIZATION_CODE.getValue());
        when(authorization.getState()).thenReturn(STATE);
        when(authorization.getAuthorizationCodeValue()).thenReturn(AUTHORIZATION_CODE);
        when(authorization.getAccessTokenValue()).thenReturn(ACCESS_TOKEN);
        lenient().when(authorization.getAccessTokenMetadata()).thenReturn("{\"key\":\"value\"}");
        lenient().when(authorization.getRefreshTokenValue()).thenReturn(REFRESH_TOKEN);

        lenient().when(authorizationRepository.findById(ID)).thenReturn(Optional.of(authorization));
        when(registeredClientRepository.findById(CLIENT_ID)).thenReturn(registeredClient);
        when(registeredClient.getId()).thenReturn(CLIENT_ID);
    }

    @Test
    void findById_findAndConvertAndReturnAuthorization_whenAuthorizationCodeGrantType() {
        mockAuthorization();

        final OAuth2Authorization result = authorizationService.findById(ID);
        assertEquals(ID, result.getId());
        assertEquals(CLIENT_ID, result.getRegisteredClientId());
        assertEquals(USERNAME, result.getPrincipalName());
        assertEquals(AuthorizationGrantType.AUTHORIZATION_CODE, result.getAuthorizationGrantType());
        assertEquals(STATE, result.getAttribute(OAuth2ParameterNames.STATE));
        assertEquals(AUTHORIZATION_CODE, result.getToken(OAuth2AuthorizationCode.class).getToken().getTokenValue());
        assertEquals(ACCESS_TOKEN, result.getAccessToken().getToken().getTokenValue());
        assertEquals("value", result.getAccessToken().getMetadata("key"));
        assertEquals(REFRESH_TOKEN, result.getRefreshToken().getToken().getTokenValue());
    }

    @Test
    void findById_findAndConvertAndReturnAuthorization_whenRefreshTokenGrantType() {
        mockAuthorization();
        when(authorization.getAuthorizationGrantType()).thenReturn(AuthorizationGrantType.REFRESH_TOKEN.getValue());

        final OAuth2Authorization result = authorizationService.findById(ID);
        assertEquals(AuthorizationGrantType.REFRESH_TOKEN, result.getAuthorizationGrantType());
    }

    @Test
    void findById_findAndConvertAndReturnAuthorization_whenNullTokens() {
        mockAuthorization();
        when(authorization.getAuthorizationGrantType()).thenReturn("unknown grant type");
        when(authorization.getState()).thenReturn(null);
        when(authorization.getAuthorizationCodeValue()).thenReturn(null);
        when(authorization.getAccessTokenValue()).thenReturn(null);
        when(authorization.getRefreshTokenValue()).thenReturn(null);

        final OAuth2Authorization result = authorizationService.findById(ID);
        assertEquals(ID, result.getId());
        assertEquals(CLIENT_ID, result.getRegisteredClientId());
        assertEquals(USERNAME, result.getPrincipalName());
        assertNull(result.getAttribute(OAuth2ParameterNames.STATE));
        assertNull(result.getToken(OAuth2AuthorizationCode.class));
        assertNull(result.getAccessToken());
        assertNull(result.getRefreshToken());
    }

    @Test
    void findById_throwException_whenInvalidMetadata() {
        mockAuthorization();
        when(authorization.getAccessTokenMetadata()).thenReturn("metadata");

        assertThrows(IllegalArgumentException.class, () -> authorizationService.findById(ID));
    }

    @Test
    void findByToken_returnAuthorization_forNullTokenType() {
        mockAuthorization();
        when(authorizationRepository.findByStateOrAuthorizationCodeValueOrAccessTokenValueOrRefreshTokenValue("token"))
                .thenReturn(Optional.of(authorization));
        when(registeredClientRepository.findById(CLIENT_ID)).thenReturn(registeredClient);
        final OAuth2Authorization result = authorizationService.findByToken("token", null);
        assertEquals(ID, result.getId());
    }

    @Test
    void findByToken_returnAuthorization_forStateTokenType() {
        mockAuthorization();
        when(authorizationRepository.findByState(STATE)).thenReturn(Optional.of(authorization));
        when(registeredClientRepository.findById(CLIENT_ID)).thenReturn(registeredClient);
        final OAuth2Authorization result = authorizationService.findByToken(STATE, new OAuth2TokenType(OAuth2ParameterNames.STATE));
        assertEquals(ID, result.getId());
    }

    @Test
    void findByToken_returnAuthorization_forAuthorizationCodeType() {
        mockAuthorization();
        when(authorizationRepository.findByAuthorizationCodeValue(AUTHORIZATION_CODE)).thenReturn(Optional.of(authorization));
        when(registeredClientRepository.findById(CLIENT_ID)).thenReturn(registeredClient);
        final OAuth2Authorization result = authorizationService.findByToken(AUTHORIZATION_CODE, new OAuth2TokenType(OAuth2ParameterNames.CODE));
        assertEquals(ID, result.getId());
    }

    @Test
    void findByToken_returnAuthorization_forAccessTokenType() {
        mockAuthorization();
        when(authorizationRepository.findByAccessTokenValue(ACCESS_TOKEN)).thenReturn(Optional.of(authorization));
        when(registeredClientRepository.findById(CLIENT_ID)).thenReturn(registeredClient);
        final OAuth2Authorization result = authorizationService.findByToken(ACCESS_TOKEN, OAuth2TokenType.ACCESS_TOKEN);
        assertEquals(ID, result.getId());
    }

    @Test
    void findByToken_returnAuthorization_forRefreshTokenType() {
        mockAuthorization();
        when(authorizationRepository.findByRefreshTokenValue(REFRESH_TOKEN)).thenReturn(Optional.of(authorization));
        when(registeredClientRepository.findById(CLIENT_ID)).thenReturn(registeredClient);
        final OAuth2Authorization result = authorizationService.findByToken(REFRESH_TOKEN, OAuth2TokenType.REFRESH_TOKEN);
        assertEquals(ID, result.getId());
    }

    @Test
    void cleanupInvalidatedAndExpiredTokens_callRepository() {
        authorizationService.cleanupInvalidatedAndExpiredTokens();
        verify(authorizationRepository).deleteAllByAccessTokenInvalidatedIsTrue();
        verify(authorizationRepository).deleteAllByRefreshTokenExpiresAtBefore(any(Instant.class));
        verify(authorizationRepository).deleteAllByAuthorizationCodeExpiresAtBefore(any(Instant.class));
    }
}
