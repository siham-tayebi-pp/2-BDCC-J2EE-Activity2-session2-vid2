package net.tayebi.jpa_enset.Repositories;

import net.tayebi.jpa_enset.entities.Role;
import net.tayebi.jpa_enset.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
 Role findRoleByRoleName(String roleName);
}
