package br.com.wsstecnologia.auth_api.controllers;

import br.com.wsstecnologia.auth_api.dtos.RegisterUserDto;
import br.com.wsstecnologia.auth_api.entities.User;
import br.com.wsstecnologia.auth_api.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/admins")
@RestController
public class AdminController {

    private final UserService userService;

    public AdminController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ResponseEntity<User> createAdministrator(@RequestBody RegisterUserDto registerUserDto) {
        User administrator = userService.createAdministrator(registerUserDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(administrator);
    }
}
