package pe.edu.galaxy.training.api.mtc.rest.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pe.edu.galaxy.training.api.mtc.rest.dto.request.CentroEvaluacionPatchDto;
import pe.edu.galaxy.training.api.mtc.rest.dto.request.CentroEvaluacionRequestDto;
import pe.edu.galaxy.training.api.mtc.rest.dto.response.CentroEvaluacionResponseDto;
import pe.edu.galaxy.training.api.mtc.rest.exceptions.BadRequestException;
import pe.edu.galaxy.training.api.mtc.rest.service.CentroEvaluacionService;

import java.net.URI;
import java.util.List;

@Slf4j
@Validated
@RestController
@RequestMapping("/v1/centros-evaluacion")
@RequiredArgsConstructor
public class CentroEvaluacionController {

    private final CentroEvaluacionService centroEvaluacionService;

    @GetMapping
    public ResponseEntity<List<CentroEvaluacionResponseDto>> findAll() {
        return ResponseEntity.ok(centroEvaluacionService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CentroEvaluacionResponseDto> findById(
            @PathVariable @Min(1) @Max(1_000_000) Long id) {
        return ResponseEntity.ok(centroEvaluacionService.findById(id));
    }

    @PostMapping
    public ResponseEntity<CentroEvaluacionResponseDto> save(
            @Valid @RequestBody CentroEvaluacionRequestDto dto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) throw new BadRequestException(bindingResult);
        CentroEvaluacionResponseDto saved = centroEvaluacionService.save(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(saved.getCeId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CentroEvaluacionResponseDto> update(
            @PathVariable @Min(1) @Max(1_000_000) Long id,
            @Valid @RequestBody CentroEvaluacionRequestDto dto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) throw new BadRequestException(bindingResult);
        return ResponseEntity.ok(centroEvaluacionService.update(id, dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<CentroEvaluacionResponseDto> patch(
            @PathVariable @Min(1) @Max(1_000_000) Long id,
            @Valid @RequestBody CentroEvaluacionPatchDto dto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) throw new BadRequestException(bindingResult);
        return ResponseEntity.ok(centroEvaluacionService.patch(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable @Min(1) @Max(1_000_000) Long id) {
        centroEvaluacionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
