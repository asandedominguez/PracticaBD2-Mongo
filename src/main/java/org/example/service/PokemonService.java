package org.example.service;

import org.example.model.Pokemon;
import org.example.repository.PokemonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PokemonService {

    private final PokemonRepository pokemonRepository;

    @Autowired
    public PokemonService(PokemonRepository pokemonRepository) {
        this.pokemonRepository = pokemonRepository;
    }

    public Pokemon upsert(Pokemon pokemon) {
        return pokemonRepository.save(pokemon);
    }

    public List<Pokemon> list() {
        return pokemonRepository.findAll();
    }

    public Optional<Pokemon> getById(String id) {
        return pokemonRepository.findById(id);
    }

    public List<Pokemon> getByAdestradorId(String idAdestrador) {
        return pokemonRepository.findByAdestradorId(idAdestrador);
    }

    public boolean deleteById(String id) {
        if (pokemonRepository.existsById(id)) {
            pokemonRepository.deleteById(id);
            return true;
        }
        return false;
    }
}