package com.berina.fitflow.identity.domain;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.hibernate.Hibernate;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class RoleMappingTest {

    @PersistenceContext
    EntityManager entityManager;

    @Test
    void seededRolesAreMapped() {
        List<RoleName> roleNames = entityManager.createQuery("select r.name from Role r", RoleName.class).getResultList();
        assertThat(roleNames).containsExactlyInAnyOrder(RoleName.ADMIN, RoleName.MEMBER, RoleName.TRAINER);
    }

    @Test
    void sameRowLoadedTwiceIsEqual() {
        Role first = findRole(RoleName.ADMIN);
        entityManager.clear();
        Role second = entityManager.find(Role.class, first.getId());

        assertThat(second).isNotSameAs(first).isEqualTo(first);
        assertThat(second.hashCode()).isEqualTo(first.hashCode());
    }

    @Test
    void proxyEqualsLoadedRoleWithoutLoadingIt() {
        Role loaded = findRole(RoleName.TRAINER);
        entityManager.clear();
        Role proxy = entityManager.getReference(Role.class, loaded.getId());

        assertThat(Hibernate.isInitialized(proxy)).isFalse();
        assertThat(proxy).isEqualTo(loaded);
        assertThat(loaded).isEqualTo(proxy);
        assertThat(Hibernate.isInitialized(proxy)).isFalse();
    }

    @Test
    void assigningSameRoleTwiceKeepsOne() {
        Role first = findRole(RoleName.MEMBER);
        entityManager.clear();
        Role againSameRole = entityManager.find(Role.class, first.getId());
        User user = new User("testUser@example.com");

        user.assignRole(first);
        user.assignRole(againSameRole);

        assertThat(user.getRoles()).hasSize(1).containsExactly(first);

    }

    private Role findRole(RoleName name) {
        return entityManager.createQuery("select r from Role r where r.name = :name", Role.class)
                .setParameter("name", name)
                .getSingleResult();
    }
}