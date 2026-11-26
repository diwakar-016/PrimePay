package com.primepay.user;
import org.springframework.data.domain.*;import org.springframework.data.jpa.repository.JpaRepository;import java.util.*;
public interface UserRepository extends JpaRepository<UserAccount,UUID>{Optional<UserAccount> findByEmailIgnoreCase(String email);boolean existsByEmailIgnoreCase(String email);Page<UserAccount> findByRole(Role role,Pageable pageable);List<UserAccount> findByParentId(UUID parentId);}
