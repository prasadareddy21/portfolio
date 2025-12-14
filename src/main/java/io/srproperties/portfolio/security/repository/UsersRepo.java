package io.srproperties.portfolio.security.repository;

import io.srproperties.portfolio.security.model.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsersRepo extends CrudRepository<User, Long> {

    Optional<User> findByUserName(String userName);
}
