package pe.edu.galaxy.training.api.mtc.rest.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.galaxy.training.api.mtc.rest.dto.response.EstadoResponseDto;
import pe.edu.galaxy.training.api.mtc.rest.service.EstadoService;

import java.util.List;

@RestController
@RequestMapping("/v1/estados")
@RequiredArgsConstructor
public class EstadoController {

    private final EstadoService estadoService;

    @GetMapping
    public ResponseEntity<List<EstadoResponseDto>> findAll() {
        return ResponseEntity.ok(estadoService.findAll());
    }

    @GetMapping("/{estCod}")
    public ResponseEntity<EstadoResponseDto> findById(@PathVariable String estCod) {
        return ResponseEntity.ok(estadoService.findById(estCod));
    }
}
