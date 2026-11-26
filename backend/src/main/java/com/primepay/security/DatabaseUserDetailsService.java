package com.primepay.security;
import com.primepay.user.UserRepository;import org.springframework.security.core.userdetails.*;import org.springframework.stereotype.Service;import java.util.UUID;
@Service public class DatabaseUserDetailsService implements UserDetailsService {
 private final UserRepository users;public DatabaseUserDetailsService(UserRepository users){this.users=users;}
 @Override public UserDetails loadUserByUsername(String email){var user=users.findByEmailIgnoreCase(email).orElseThrow(()->new UsernameNotFoundException("Account not found"));return User.withUsername(user.getId().toString()).password(user.getPasswordHash()).roles(user.getRole().name()).disabled(!"ACTIVE".equals(user.getStatus())).build();}
}
