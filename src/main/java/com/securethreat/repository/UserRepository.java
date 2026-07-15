package com.securethreat.repository;

import com.securethreat.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/** Spring Data repository for {@link User} entities. */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /** Finds a user by their username. */
    Optional<User> findByUsername(String username);

    /** Finds a user by their email address. */
    Optional<User> findByEmail(String email);

    /** Returns {@code true} if a user with the given username exists. */
    boolean existsByUsername(String username);

    /** Returns {@code true} if a user with the given email exists. */
    boolean existsByEmail(String email);
}
