package io.srproperties.portfolio.security.service;

import io.srproperties.portfolio.security.mapper.SecurityUser;
import io.srproperties.portfolio.security.model.User;
import io.srproperties.portfolio.security.repository.UsersRepo;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class JpaUserDetailService implements UserDetailsService {

    private final UsersRepo usersRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> user = usersRepo.findByUserName(username);

        return user.map(SecurityUser::new).orElseThrow(()
                -> new UsernameNotFoundException("Username not found: " + username));

    }
}
