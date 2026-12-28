--insert valid tenants
INSERT INTO tenants (slug, name) VALUES ('power-gym', 'PowerGym');
INSERT INTO tenants (slug, name) VALUES ('fit-life', 'FitLife');

--insert valid users
INSERT INTO users (tenant_id, email)
VALUES ((SELECT id FROM tenants WHERE slug = 'power-gym'), 'TestUser@Example.com');