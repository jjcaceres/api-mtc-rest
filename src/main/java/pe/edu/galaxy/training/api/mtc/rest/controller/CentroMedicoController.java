package pe.edu.galaxy.training.api.mtc.rest.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pe.edu.galaxy.training.api.mtc.rest.dto.request.CentroMedicoPatchDto;
import pe.edu.galaxy.training.api.mtc.rest.dto.request.CentroMedicoRequestDto;
import pe.edu.galaxy.training.api.mtc.rest.dto.response.CentroMedicoResponseDto;
import pe.edu.galaxy.training.api.mtc.rest.exceptions.BadRequestException;
import pe.edu.galaxy.training.api.mtc.rest.service.CentroMedicoService;

import java.net.URI;
import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Slf4j
@Validated
@RestController
@RequestMapping("/v1/centros-medicos")
@RequiredArgsConstructor
public class CentroMedicoController {

    private final CentroMedicoService centroMedicoService;

    @GetMapping
    public ResponseEntity<List<CentroMedicoResponseDto>> findAll() {
        return ResponseEntity.ok(centroMedicoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CentroMedicoResponseDto> findById(
            @PathVariable @Min(1) @Max(1_000_000) Long id) {
        return ResponseEntity.ok(centroMedicoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<CentroMedicoResponseDto> save(
            @Valid @RequestBody CentroMedicoRequestDto dto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) throw new BadRequestException(bindingResult);
        CentroMedicoResponseDto saved = centroMedicoService.save(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(saved.getCmId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CentroMedicoResponseDto> update(
            @PathVariable @Min(1) @Max(1_000_000) Long id,
            @Valid @RequestBody CentroMedicoRequestDto dto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) throw new BadRequestException(bindingResult);
        return ResponseEntity.ok(centroMedicoService.update(id, dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<CentroMedicoResponseDto> patch(
            @PathVariable @Min(1) @Max(1_000_000) Long id,
            @Valid @RequestBody CentroMedicoPatchDto dto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) throw new BadRequestException(bindingResult);
        return ResponseEntity.ok(centroMedicoService.patch(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable @Min(1) @Max(1_000_000) Long id) {
        centroMedicoService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/hateoas")
    public ResponseEntity<CollectionModel<EntityModel<CentroMedicoResponseDto>>> findAllHateoas() {
        List<EntityModel<CentroMedicoResponseDto>> items = centroMedicoService.findAll().stream()
                .map(c -> EntityModel.of(c,
                        linkTo(methodOn(CentroMedicoController.class).findById(c.getCmId())).withSelfRel(),
                        linkTo(methodOn(CentroMedicoController.class).findAllHateoas()).withRel("all")))
                .toList();
        CollectionModel<EntityModel<CentroMedicoResponseDto>> model = CollectionModel.of(items,
                linkTo(methodOn(CentroMedicoController.class).findAllHateoas()).withSelfRel());
        return ResponseEntity.ok(model);
    }

    @GetMapping("/pagin")
    public ResponseEntity<Page<CentroMedicoResponseDto>> findPaginado(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "nomCentro") String field,
            @RequestParam(defaultValue = "ASC") String order) {
        return ResponseEntity.ok(centroMedicoService.findPaginado(page, size, field, order));
    }
}
