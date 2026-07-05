package com.cityambulance.cityambulance.user.repository;

import com.cityambulance.cityambulance.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);
    boolean existsByMobileNumber(String mobileNumber);
    boolean existsByEmailAndIdNot(String email, Long id);
    boolean existsByMobileNumberAndIdNot(String mobileNumber, Long id);
}
