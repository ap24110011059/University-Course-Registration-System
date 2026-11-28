package com.university.security;
import com.university.repository.UserRepository; import org.springframework.security.core.userdetails.*; import org.springframework.stereotype.Service;
@Service public class CustomUserDetailsService implements UserDetailsService { private final UserRepository users; public CustomUserDetailsService(UserRepository u){users=u;} public UserDetails loadUserByUsername(String email){return users.findByEmail(email).orElseThrow(()->new UsernameNotFoundException("Account not found"));} }
