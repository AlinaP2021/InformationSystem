package org.example.repository;

import org.example.entity.Authorization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Repository
public interface AuthorizationRepository extends JpaRepository<Authorization, String> {

    Optional<Authorization> findByState(String state);

    Optional<Authorization> findByAuthorizationCodeValue(String authorizationCode);

    Optional<Authorization> findByAccessTokenValue(String accessToken);

    Optional<Authorization> findByRefreshTokenValue(String refreshToken);

    @Query("select a from Authorization a where a.state = :token"
            + " or a.authorizationCodeValue = :token"
            + " or a.accessTokenValue = :token"
            + " or a.refreshTokenValue = :token")
    Optional<Authorization> findByStateOrAuthorizationCodeValueOrAccessTokenValueOrRefreshTokenValue(@Param("token") String token);

    List<Authorization> findAllByPrincipalName(String principal);

    @Query("select distinct auth.principalName from Authorization auth")
    List<String> findAllDistinctPrincipals();

    void deleteAllByAccessTokenInvalidatedIsTrue();

    void deleteAllByRefreshTokenExpiresAtBefore(Instant instant);

    @Modifying
    @Query("delete from Authorization a where a.authorizationCodeExpiresAt < :instant"
            + " and a.accessTokenValue is null and a.refreshTokenValue is null")
    void deleteAllByAuthorizationCodeExpiresAtBefore(@Param("instant") Instant instant);
}
