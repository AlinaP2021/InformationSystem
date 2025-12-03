package org.example.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.security.OAuthFlow;
import io.swagger.v3.oas.models.security.OAuthFlows;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(title = "Information System API"))
@RequiredArgsConstructor
public class OpenAPIConfiguration {

    @Value("${springdoc.swagger-ui.oauth.issuer-uri}")
    private String issueUri;

    @Bean
    public OpenAPI customizeOpenAPI() {
        final String securitySchemeName = "OAuth2 security";
        final OAuthFlow flow = new OAuthFlow()
                .authorizationUrl(issueUri.concat("/oauth2/authorize"))
                .tokenUrl(issueUri.concat("/oauth2/token"));
        return new OpenAPI()
                .addSecurityItem(new SecurityRequirement()
                        .addList(securitySchemeName))
                .components(new Components()
                        .addSecuritySchemes(securitySchemeName, new SecurityScheme()
                                .name(securitySchemeName)
                                .type(SecurityScheme.Type.OAUTH2)
                                .flows(new OAuthFlows()
                                        .authorizationCode(flow))));
    }
}
