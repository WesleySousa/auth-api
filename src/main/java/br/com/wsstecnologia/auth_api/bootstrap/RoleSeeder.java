package br.com.wsstecnologia.auth_api.bootstrap;

import br.com.wsstecnologia.auth_api.entities.Role;
import br.com.wsstecnologia.auth_api.entities.RoleEnum;
import br.com.wsstecnologia.auth_api.repositories.RoleRepository;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Map;
import java.util.Optional;

@Component
public class RoleSeeder implements ApplicationListener<ContextRefreshedEvent> {

    private final RoleRepository roleRepository;

    public RoleSeeder(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public void onApplicationEvent(ContextRefreshedEvent event) {
        this.loadRoles();
    }

    private void loadRoles() {
        RoleEnum[] roleNames = RoleEnum.values();
        Map<RoleEnum, String> roleDescriptionMap = Map.of(
                RoleEnum.USER, "Default user role",
                RoleEnum.ADMIN, "Administrator role",
                RoleEnum.SUPER_ADMIN, "Super Administrator role"
        );

        Arrays.stream(roleNames)
                .forEach(roleName -> {
                    Optional<Role> roleOptional =roleRepository.findByName(roleName);

                    roleOptional.ifPresentOrElse(System.out::println,
                            () -> {
                                Role roleToCreate = new Role();
                                roleToCreate.setName(roleName);
                                roleToCreate.setDescription(roleDescriptionMap.get(roleName));
                                roleRepository.save(roleToCreate);
                            });
                });
    }
}
