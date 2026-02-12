package br.com.wsstecnologia.auth_api.bootstrap;

import br.com.wsstecnologia.auth_api.entities.Role;
import br.com.wsstecnologia.auth_api.entities.RoleEnum;
import br.com.wsstecnologia.auth_api.entities.User;
import br.com.wsstecnologia.auth_api.repositories.RoleRepository;
import br.com.wsstecnologia.auth_api.repositories.UserRepository;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class SuperAdminSeeder implements ApplicationListener<ContextRefreshedEvent> {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public SuperAdminSeeder(RoleRepository roleRepository,
                            UserRepository userRepository,
                            PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void onApplicationEvent(ContextRefreshedEvent event) {
        this.createSuperAdministrator();
    }

    private void createSuperAdministrator() {
        String fullName = "Super Admin";
        String email = "super.admin@email.com";
        String password = "123456";

        Optional<Role> roleOptional = roleRepository.findByName(RoleEnum.SUPER_ADMIN);
        Optional<User> userExistsOptional = userRepository.findByEmail(email);
        if (roleOptional.isEmpty() || userExistsOptional.isPresent()) {
            return;
        }

        var user = new User();
        user.setFullName(fullName);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(roleOptional.get());
        userRepository.save(user);
    }
}
