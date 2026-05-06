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
import pe.edu.galaxy.training.api.mtc.rest.dto.request.EscuelaPatchDto;
import pe.edu.galaxy.training.api.mtc.rest.dto.request.EscuelaRequestDto;
import pe.edu.galaxy.training.api.mtc.rest.dto.response.EscuelaResponseDto;
import pe.edu.galaxy.training.api.mtc.rest.exceptions.BadRequestException;
import pe.edu.galaxy.training.api.mtc.rest.service.EscuelaService;

import java.net.URI;
import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Slf4j
@Validated
@RestController
@RequestMapping("/v1/escuelas")
@RequiredArgsConstructor
public class EscuelaController {

    private final EscuelaService escuelaService;

    @GetMapping
    public ResponseEntity<List<EscuelaResponseDto>> findAll() {
        List<EscuelaResponseDto> list = escuelaService.findAll();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EscuelaResponseDto> findById(
            @PathVariable @Min(1) @Max(1_000_000) Long id) {
        return ResponseEntity.ok(escuelaService.findById(id));
    }

    @PostMapping
    public ResponseEntity<EscuelaResponseDto> save(
            @Valid @RequestBody EscuelaRequestDto dto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) throw new BadRequestException(bindingResult);
        EscuelaResponseDto saved = escuelaService.save(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(saved.getEscId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EscuelaResponseDto> update(
            @PathVariable @Min(1) @Max(1_000_000) Long id,
            @Valid @RequestBody EscuelaRequestDto dto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) throw new BadRequestException(bindingResult);
        return ResponseEntity.ok(escuelaService.update(id, dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<EscuelaResponseDto> patch(
            @PathVariable @Min(1) @Max(1_000_000) Long id,
            @Valid @RequestBody EscuelaPatchDto dto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) throw new BadRequestException(bindingResult);
        return ResponseEntity.ok(escuelaService.patch(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable @Min(1) @Max(1_000_000) Long id) {
        escuelaService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/hateoas")
    public ResponseEntity<CollectionModel<EntityModel<EscuelaResponseDto>>> findAllHateoas() {
        List<EntityModel<EscuelaResponseDto>> items = escuelaService.findAll().stream()
                .map(e -> EntityModel.of(e,
                        linkTo(methodOn(EscuelaController.class).findById(e.getEscId())).withSelfRel(),
                        linkTo(methodOn(EscuelaController.class).findAllHateoas()).withRel("all")))
                .toList();
        CollectionModel<EntityModel<EscuelaResponseDto>> model = CollectionModel.of(items,
                linkTo(methodOn(EscuelaController.class).findAllHateoas()).withSelfRel());
        return ResponseEntity.ok(model);
    }

    @GetMapping("/pagin")
    public ResponseEntity<Page<EscuelaResponseDto>> findPaginado(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "nomCentro") String field,
            @RequestParam(defaultValue = "ASC") String order) {
        return ResponseEntity.ok(escuelaService.findPaginado(page, size, field, order));
    }
}
