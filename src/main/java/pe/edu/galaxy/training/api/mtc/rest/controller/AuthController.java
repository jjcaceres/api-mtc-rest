package pe.edu.galaxy.training.api.mtc.rest.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.galaxy.training.api.mtc.rest.dto.request.AuthRequestDto;
import pe.edu.galaxy.training.api.mtc.rest.service.AuthService;

@RestController
@RequestMapping("/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/validar")
    public ResponseEntity<Void> validar(@RequestBody AuthRequestDto dto) {
        if (authService.validar(dto.getUsername(), dto.getPassword())) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.status(401).build();
    }
}
