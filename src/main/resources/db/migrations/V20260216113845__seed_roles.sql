-- Migration: seed_roles

INSERT INTO roles (name)
VALUES ('ROLE_USER'),
       ('ROLE_ADMIN')
ON DUPLICATE KEY UPDATE name = name;