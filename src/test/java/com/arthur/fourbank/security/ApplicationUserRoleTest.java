package com.arthur.fourbank.security;

import org.junit.jupiter.api.Test;
import org.springframework.security.core.GrantedAuthority;

import static org.assertj.core.api.Assertions.assertThat;

class ApplicationUserRoleTest {

    @Test
    void normalHasOnlyPersonalAccountPermissions() {
        assertThat(ApplicationUserRole.NORMAL.getGrantedAuthorities())
                .extracting(GrantedAuthority::getAuthority)
                .containsExactlyInAnyOrder("ROLE_NORMAL", "normal:read", "normal:write");
    }

    @Test
    void empresaHasOnlyBusinessAccountPermissions() {
        assertThat(ApplicationUserRole.EMPRESA.getGrantedAuthorities())
                .extracting(GrantedAuthority::getAuthority)
                .containsExactlyInAnyOrder("ROLE_EMPRESA", "empresa:read", "empresa:write");
    }

    @Test
    void adminHasBothSetsOfPermissionsAndOnlyTheAdminRole() {
        assertThat(ApplicationUserRole.ADMIN.getGrantedAuthorities())
                .extracting(GrantedAuthority::getAuthority)
                .containsExactlyInAnyOrder("ROLE_ADMIN", "normal:read", "normal:write",
                        "empresa:read", "empresa:write");
    }
}
