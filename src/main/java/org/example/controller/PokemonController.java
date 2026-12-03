package org.example.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.example.model.Pokemon;
import org.example.service.PokemonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(PokemonController.MAPPING)
public class PokemonController {

    public static final String MAPPING = "/pokemons";

    @Autowired
    private PokemonService pokemonService;

    @Operation(summary = "Crear un novo Pokémon")
    @PostMapping("/pokemon")
    public Pokemon crearPokemon(@RequestBody Pokemon pokemon) {
        return pokemonService.upsert(pokemon);
    }

    @Operation(summary = "Obter todos os Pokémons")
    @GetMapping("/pokemons")
    public List<Pokemon> obterPokemons() {
        return pokemonService.list();
    }

    @Operation(summary = "Obter Pokémon por ID")
    @GetMapping("/pokemon/{id}")
    public ResponseEntity<Pokemon> obterPokemonPorId(@PathVariable String id) {
        Optional<Pokemon> pokemon = pokemonService.getById(id);
        return pokemon.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Actualizar un Pokémon")
    @PutMapping("/pokemon/{id}")
    public ResponseEntity<Pokemon> actualizarPokemon(@PathVariable String id, @RequestBody Pokemon pokemonDetails) {
        Optional<Pokemon> pokemonOptional = pokemonService.getById(id);
        if (pokemonOptional.isPresent()) {
            Pokemon pokemon = pokemonOptional.get();
            pokemon.setNome(pokemonDetails.getNome());
            pokemon.setTipo(pokemonDetails.getTipo());
            pokemon.setNivel(pokemonDetails.getNivel());
            pokemon.setHabilidades(pokemonDetails.getHabilidades());
            pokemon.setIdAdestrador(pokemonDetails.getIdAdestrador());
            Pokemon pokemonActualizado = pokemonService.upsert(pokemon);
            return ResponseEntity.ok(pokemonActualizado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Eliminar un Pokémon")
    @DeleteMapping("/pokemon/{id}")
    public ResponseEntity<Void> eliminarPokemon(@PathVariable String id) {
        if (pokemonService.deleteById(id)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}