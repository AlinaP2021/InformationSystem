package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.converter.AuthorizationConverter;
import org.example.domain.Authorization;
import org.example.repository.AuthorizationRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.oauth2.core.endpoint.OAuth2ParameterNames;
import org.springframework.security.oauth2.server.authorization.OAuth2Authorization;
import org.springframework.security.oauth2.server.authorization.OAuth2AuthorizationService;
import org.springframework.security.oauth2.server.authorization.OAuth2TokenType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthorizationService implements OAuth2AuthorizationService {

    private final AuthorizationRepository authorizationRepository;
    private final AuthorizationConverter authorizationConverter;

    @Override
    public void save(OAuth2Authorization authorization) {
        authorizationRepository.save(authorizationConverter.toEntity(authorization));
    }

    @Override
    public void remove(OAuth2Authorization authorization) {
        authorizationRepository.deleteById(authorization.getId());
    }

    @Override
    public OAuth2Authorization findById(String id) {
        return authorizationRepository.findById(id).map(authorizationConverter::toObject).orElse(null);
    }

    @Override
    public OAuth2Authorization findByToken(String token, OAuth2TokenType tokenType) {
        final Optional<Authorization> result;
        if (tokenType == null) {
            result = authorizationRepository.findByStateOrAuthorizationCodeValueOrAccessTokenValueOrRefreshTokenValue(token);
        } else if (OAuth2ParameterNames.STATE.equals(tokenType.getValue())) {
            result = authorizationRepository.findByState(token);
        } else if (OAuth2ParameterNames.CODE.equals(tokenType.getValue())) {
            result = authorizationRepository.findByAuthorizationCodeValue(token);
        } else if (OAuth2ParameterNames.ACCESS_TOKEN.equals(tokenType.getValue())) {
            result = authorizationRepository.findByAccessTokenValue(token);
        } else if (OAuth2ParameterNames.REFRESH_TOKEN.equals(tokenType.getValue())) {
            result = authorizationRepository.findByRefreshTokenValue(token);
        } else {
            result = Optional.empty();
        }

        return result.map(authorizationConverter::toObject).orElse(null);
    }

    @Transactional
    @Scheduled(fixedRate = 30000)
    public void cleanupInvalidatedAndExpiredTokens() {
        authorizationRepository.deleteAllByAccessTokenInvalidatedIsTrue();
        authorizationRepository.deleteAllByRefreshTokenExpiresAtBefore(Instant.now());
        authorizationRepository.deleteAllByAuthorizationCodeExpiresAtBefore(Instant.now());
    }
}
