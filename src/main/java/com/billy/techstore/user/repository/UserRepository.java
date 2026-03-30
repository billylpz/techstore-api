package com.billy.techstore.user.repository;


import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

import com.billy.techstore.shared.repository.BaseRepository;
import com.billy.techstore.user.entity.User;

public interface UserRepository extends BaseRepository<User> {
    Optional<User> findByUsername(String username);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);

    @Query("select u from User u where lower(u.name) like lower(concat('%',:term,'%')) or lower(u.lastname) like lower(concat('%',:term,'%'))")
    Page<User> findByNameOrLastname(String term, Pageable pageable);

    //for updates validations
    boolean existsByEmailAndIdNot(String email, Long id);
    boolean existsByUsernameAndIdNot(String username, Long id);
}