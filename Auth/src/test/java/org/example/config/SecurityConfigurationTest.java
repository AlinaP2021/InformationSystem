package org.example.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.server.authorization.token.OAuth2TokenClaimsContext;
import org.springframework.security.oauth2.server.authorization.token.OAuth2TokenClaimsSet;
import org.springframework.security.oauth2.server.authorization.token.OAuth2TokenCustomizer;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(MockitoExtension.class)
class SecurityConfigurationTest {

    @InjectMocks
    private SecurityConfiguration authSecurityConfiguration;

    @Test
    void opaqueTokenIntrospectionCustomizer_addRolesToClaims() {
        final OAuth2TokenCustomizer<OAuth2TokenClaimsContext> customizer = authSecurityConfiguration.opaqueTokenIntrospectionCustomizer();
        final Set<GrantedAuthority> authorities = Set.of(new SimpleGrantedAuthority("admin"));
        final Authentication authentication = new UsernamePasswordAuthenticationToken("username", "password", authorities);
        final OAuth2TokenClaimsContext context = OAuth2TokenClaimsContext.with(OAuth2TokenClaimsSet.builder())
                .principal(authentication)
                .build();

        customizer.customize(context);
        assertTrue(context.getClaims().build().getClaims().containsKey("roles"));
    }
}
