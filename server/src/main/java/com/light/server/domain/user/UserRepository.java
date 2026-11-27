// 유저 DB 조회 및 저장을 담당하는 레포지토리
package com.light.server.domain.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);     // 이메일 중복 확인

    Optional<User> findByEmail(String email); // 이메일로 유저 조회
}
