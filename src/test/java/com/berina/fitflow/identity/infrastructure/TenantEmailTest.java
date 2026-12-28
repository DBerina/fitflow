package com.berina.fitflow.identity.infrastructure;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@Transactional
@Sql("/sql/fitness-center-baseline.sql")
class TenantEmailTest {
    @Autowired
    JdbcTemplate jdbc;

    private static final String INSERT_USER =
            "INSERT INTO users (tenant_id, email) values (?, ?)";

    private long tenantId(String slug) {
        return jdbc.queryForObject("SELECT id FROM tenants WHERE slug = ?", Long.class, slug);
    }

    @Test
    void rejectsSameEmailInSameTenantIgnoringCase() {
        long powerGym = tenantId("power-gym");

        assertThatThrownBy(() -> jdbc.update(INSERT_USER, powerGym, "testuser@example.com"))
                .isInstanceOf(DuplicateKeyException.class)
                .hasMessageContaining("ux_users_tenant_email");
    }

    @Test
    void acceptsSameEmailInAnotherTenant() {
        long fitLife = tenantId("fit-life");

        int insertedRow = jdbc.update(INSERT_USER, fitLife, "TestUser@Example.com");

        assertThat(insertedRow).isEqualTo(1);
    }
}