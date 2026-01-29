package com.sangamesh.jira_lite.repository;

import com.sangamesh.jira_lite.entity.RefreshToken;
import com.sangamesh.jira_lite.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    Optional<RefreshToken> findByToken(String token);
    void deleteByUser_Id(Long userId);


    Optional<RefreshToken> findByUserId(Long userId);
}
