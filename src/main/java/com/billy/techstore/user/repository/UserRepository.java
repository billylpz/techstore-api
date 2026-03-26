package com.billy.techstore.user.repository;


import java.util.Optional;
import com.billy.techstore.shared.repository.BaseRepository;
import com.billy.techstore.user.entity.User;

public interface UserRepository extends BaseRepository<User> {
    Optional<User> findByUsername(String username);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);

    //for updates
    boolean existsByEmailAndIdNot(String email, Long id);
    boolean existsByUsernameAndIdNot(String username, Long id);
}