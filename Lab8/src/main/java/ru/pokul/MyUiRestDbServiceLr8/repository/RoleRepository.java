package ru.pokul.MyUiRestDbServiceLr8.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.pokul.MyUiRestDbServiceLr8.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByName(String name);
}
