package br.com.wsstecnologia.auth_api.services;

import br.com.wsstecnologia.auth_api.dtos.LoginUserDto;
import br.com.wsstecnologia.auth_api.dtos.RegisterUserDto;
import br.com.wsstecnologia.auth_api.entities.Role;
import br.com.wsstecnologia.auth_api.entities.RoleEnum;
import br.com.wsstecnologia.auth_api.entities.User;
import br.com.wsstecnologia.auth_api.exceptions.UserAlreadyExistsException;
import br.com.wsstecnologia.auth_api.repositories.RoleRepository;
import br.com.wsstecnologia.auth_api.repositories.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthenticationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final RoleRepository roleRepository;

    public AuthenticationService(UserRepository userRepository,
                                 PasswordEncoder passwordEncoder,
                                 AuthenticationManager authenticationManager,
                                 RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.roleRepository = roleRepository;
    }

    public User singup(RegisterUserDto input) {
        Optional<User> userRegistered = userRepository.findByEmail(input.getEmail());
        if (userRegistered.isPresent()) {
            throw new UserAlreadyExistsException();
        }

        Optional<Role> roleOptional = roleRepository.findByName(RoleEnum.USER);
        if (roleOptional.isEmpty()) {
            return null;
        }

        User user = new User();
        user.setFullName(input.getFullName());
        user.setEmail(input.getEmail());
        user.setPassword(passwordEncoder.encode(input.getPassword()));
        user.setRole(roleOptional.get());

        return userRepository.save(user);
    }

    public User authenticate(LoginUserDto input) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(input.getEmail(), input.getPassword()));

        return userRepository.findByEmail(input.getEmail())
                .orElseThrow();
    }

}

