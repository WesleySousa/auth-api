package br.com.wsstecnologia.auth_api.repositories;

import br.com.wsstecnologia.auth_api.entities.Role;
import br.com.wsstecnologia.auth_api.entities.RoleEnum;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends CrudRepository<Role, Long> {

    Optional<Role> findByName(RoleEnum name);
}
