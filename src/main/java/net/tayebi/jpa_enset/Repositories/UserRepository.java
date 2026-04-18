package net.tayebi.jpa_enset.Repositories;

import net.tayebi.jpa_enset.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
//cad component de couche dao
public interface UserRepository extends JpaRepository<User , String> {
User findUserByUsername(String username);// ca c springData
}
