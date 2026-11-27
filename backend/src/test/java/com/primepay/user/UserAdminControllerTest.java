package com.primepay.user;

import com.primepay.common.AuditService;
import com.primepay.wallet.WalletService;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.UUID;

import static org.mockito.Mockito.*;

class UserAdminControllerTest {
    @Test
    void statusChangePersistsUpdatedUser() {
        UserRepository users = mock(UserRepository.class);
        PasswordEncoder encoder = mock(PasswordEncoder.class);
        WalletService wallets = mock(WalletService.class);
        AuditService audit = mock(AuditService.class);
        UserAccount user = mock(UserAccount.class);
        Authentication actor = mock(Authentication.class);
        UUID userId = UUID.randomUUID();

        when(users.findById(userId)).thenReturn(Optional.of(user));
        when(users.save(user)).thenReturn(user);
        when(user.getId()).thenReturn(userId);
        when(user.getRole()).thenReturn(Role.CUSTOMER);
        when(user.getStatus()).thenReturn("SUSPENDED");
        when(user.getFullName()).thenReturn("Demo User");
        when(user.getEmail()).thenReturn("demo@example.com");
        when(actor.getName()).thenReturn("admin");

        UserAdminController controller = new UserAdminController(users, encoder, wallets, audit);
        controller.status(userId, new UserAdminController.StatusUpdate("SUSPENDED"), actor);

        verify(user).setStatus("SUSPENDED");
        verify(users).save(user);
        verify(audit).record("admin", "USER_STATUS_CHANGED", "USER", userId.toString(), "status=SUSPENDED");
    }
}
