package org.rest.dms_document_management_system.module.user.repositoty.user;


import org.rest.dms_document_management_system.module.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String userName);
    boolean existsByUsername(String userName);

}
