package com.thedeloitteproject.blog_rest_api.security;


import com.thedeloitteproject.blog_rest_api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CustomUserDetailService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String usernameOrEmail) throws UsernameNotFoundException{
        com.thedeloitteproject.blog_rest_api.entity.User user = userRepository.findByUsernameOrEmail(usernameOrEmail,usernameOrEmail)
                .orElseThrow(()-> new UsernameNotFoundException("User not Found with username or email: "+ usernameOrEmail));
                  Set<GrantedAuthority> authorities;
        authorities = ((com.thedeloitteproject.blog_rest_api.entity.User) user)
                .getRoles()
      .stream()
      .map(role -> new SimpleGrantedAuthority(role.getName())).collect(Collectors.toSet());
        return new User(
                user.getUsername(),
                user.getPassword(),
                authorities
        );
    }
}
