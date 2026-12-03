package org.example.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.example.model.Adestrador;
import org.example.service.AdestradorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(AdestradorController.MAPPING)
public class AdestradorController {

    public static final String MAPPING = "/adestradores";

    @Autowired
    private AdestradorService adestradorService;

    @Operation(summary = "Crear un novo adestrador")
    @PostMapping("/adestrador")
    public Adestrador crearAdestrador(@RequestBody Adestrador adestrador) {
        return adestradorService.upsert(adestrador);
    }

    @Operation(summary = "Obter todos os adestradores")
    @GetMapping("/adestradores")
    public List<Adestrador> obterAdestradores() {
        return adestradorService.list();
    }

    @Operation(summary = "Obter adestrador por ID")
    @GetMapping("/adestrador/{id}")
    public ResponseEntity<Adestrador> obterAdestradorPorId(@PathVariable String id) {
        Optional<Adestrador> adestrador = adestradorService.getById(id);
        return adestrador.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Actualizar un adestrador")
    @PutMapping("/adestrador/{id}")
    public ResponseEntity<Adestrador> actualizarAdestrador(@PathVariable String id, @RequestBody Adestrador adestradorDetails) {
        Optional<Adestrador> adestradorOptional = adestradorService.getById(id);
        if (adestradorOptional.isPresent()) {
            Adestrador adestrador = adestradorOptional.get();
            adestrador.setNome(adestradorDetails.getNome());
            adestrador.setIdade(adestradorDetails.getIdade());
            adestrador.setCidade(adestradorDetails.getCidade());
            Adestrador adestradorActualizado = adestradorService.upsert(adestrador);
            return ResponseEntity.ok(adestradorActualizado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Eliminar un adestrador")
    @DeleteMapping("/adestrador/{id}")
    public ResponseEntity<Void> eliminarAdestrador(@PathVariable String id) {
        if (adestradorService.deleteById(id)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}