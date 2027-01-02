package com.berina.fitflow.identity.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class UserTest {

    @Test
    void newUserStartsActive() {
        User user = new User("testUser@example.com");
        assertThat(user.getStatus()).isEqualTo(UserStatus.ACTIVE);
    }

    @Test
    void rejectsNullEmail() {
        assertThatThrownBy(() -> new User(null)).isInstanceOf(NullPointerException.class).hasMessage("Email must not be null");
    }

    @Test
    void rejectsNullRole() {
        User user = new User("testUser@example.com");
        assertThatThrownBy(() -> user.assignRole(null)).isInstanceOf(NullPointerException.class).hasMessage("Role must not be null");
    }

    @Test
    void rolesCannotBeChangedFromOutside() {
        User user = new User("testUser@example.com");
        assertThatThrownBy(() -> user.getRoles().clear()).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void newUsersAreOnlyEqualToThemselves() {
        User testUser = new User("testUser@example.com");
        User sameEmailUser = new User("testUser@example.com");
        assertThat(testUser).isEqualTo(testUser);
        assertThat(testUser).isNotEqualTo(sameEmailUser);
        assertThat(testUser.hashCode()).isEqualTo(sameEmailUser.hashCode());
    }
}