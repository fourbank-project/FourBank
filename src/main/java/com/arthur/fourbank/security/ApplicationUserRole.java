package com.arthur.fourbank.security;

import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.EnumSet;
import java.util.Set;
import java.util.stream.Collectors;

public enum ApplicationUserRole {
    NORMAL(EnumSet.of(ApplicationUserPermition.NORMAL_READ, ApplicationUserPermition.NORMAL_WRITE)),
    EMPRESA(EnumSet.of(ApplicationUserPermition.EMPRESA_READ, ApplicationUserPermition.EMPRESA_WRITE)),
    ADMIN(EnumSet.of(ApplicationUserPermition.NORMAL_READ, ApplicationUserPermition.NORMAL_WRITE,
            ApplicationUserPermition.EMPRESA_READ, ApplicationUserPermition.EMPRESA_WRITE));

    private final Set<ApplicationUserPermition> permissions;

    ApplicationUserRole(Set<ApplicationUserPermition> permissions) {
        this.permissions = permissions;
    }

    public Set<ApplicationUserPermition> getPermissions() {
        return permissions;
    }

    public Set<SimpleGrantedAuthority> getGrantedAuthorities(){
        Set<SimpleGrantedAuthority> permissions = getPermissions().stream()
                .map(permission -> new SimpleGrantedAuthority(permission.getPermission()))
                .collect(Collectors.toSet());
        permissions.add(new SimpleGrantedAuthority("ROLE_" + this.name()));
        return  permissions;
    }
}
