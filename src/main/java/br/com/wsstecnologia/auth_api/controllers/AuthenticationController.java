package br.com.wsstecnologia.auth_api.controllers;

import br.com.wsstecnologia.auth_api.dtos.LoginResponseDto;
import br.com.wsstecnologia.auth_api.dtos.LoginUserDto;
import br.com.wsstecnologia.auth_api.dtos.RegisterUserDto;
import br.com.wsstecnologia.auth_api.entities.User;
import br.com.wsstecnologia.auth_api.services.AuthenticationService;
import br.com.wsstecnologia.auth_api.services.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/auth")
@RestController
public class AuthenticationController {
    private final JwtService jwtService;
    private AuthenticationService authenticationService;

    public AuthenticationController(JwtService jwtService,
                                    AuthenticationService authenticationService) {
        this.jwtService = jwtService;
        this.authenticationService = authenticationService;
    }

    @PostMapping("singup")
    public ResponseEntity<User> register(
            @RequestBody RegisterUserDto registerUserDto) {
        User registeredUser = authenticationService.singup(registerUserDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(registeredUser);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> authenticate(@RequestBody LoginUserDto loginUserDto) {
        User authenticatedUser = authenticationService.authenticate(loginUserDto);

        String jwtToken = jwtService.generateToken(authenticatedUser);

        LoginResponseDto loginResponse = new LoginResponseDto();
        loginResponse.setToken(jwtToken);
        loginResponse.setExpiresIn(jwtService.getExpirationTime());

        return ResponseEntity.ok(loginResponse);
    }

}
