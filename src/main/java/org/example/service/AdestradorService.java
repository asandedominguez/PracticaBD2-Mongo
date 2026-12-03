package org.example.service;

import org.example.model.Adestrador;
import org.example.repository.AdestradorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdestradorService {

    private final AdestradorRepository adestradorRepository;

    @Autowired
    public AdestradorService(AdestradorRepository adestradorRepository) {
        this.adestradorRepository = adestradorRepository;
    }

    public Adestrador upsert(Adestrador adestrador) {
        return adestradorRepository.save(adestrador);
    }

    public List<Adestrador> list() {
        return adestradorRepository.findAll();
    }

    public Optional<Adestrador> getById(String id) {
        return adestradorRepository.findById(id);
    }

    public boolean deleteById(String id) {
        if (adestradorRepository.existsById(id)) {
            adestradorRepository.deleteById(id);
            return true;
        }
        return false;
    }
}