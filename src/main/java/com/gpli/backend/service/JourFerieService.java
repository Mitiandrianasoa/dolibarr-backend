package com.gpli.backend.service;

import com.gpli.backend.entity.JourFerie;
import com.gpli.backend.repository.JourFerieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JourFerieService {

    @Autowired
    private JourFerieRepository jourFerieRepository;

    public List<JourFerie> getAll() {
        return jourFerieRepository.findAllByOrderByDateFerieAsc();
    }

    public Optional<JourFerie> getById(Long id) {
        return jourFerieRepository.findById(id);
    }

    public JourFerie create(JourFerie jourFerie) {
        if (jourFerie.getDateFerie() != null
                && jourFerieRepository.findByDateFerie(jourFerie.getDateFerie()).isPresent()) {
            throw new RuntimeException("Un jour férié existe déjà pour cette date");
        }
        return jourFerieRepository.save(jourFerie);
    }

    public JourFerie update(Long id, JourFerie details) {
        JourFerie existing = jourFerieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Jour férié non trouvé avec l'id: " + id));

        if (details.getLibelle() != null) {
            existing.setLibelle(details.getLibelle());
        }
        if (details.getPourcentage() != null) {
            existing.setPourcentage(details.getPourcentage());
        }
        if (details.getFixe() != null) {
            existing.setFixe(details.getFixe());
        }
        if (details.getDateFerie() != null) {
            Optional<JourFerie> duplicate = jourFerieRepository.findByDateFerie(details.getDateFerie());
            if (duplicate.isPresent() && !duplicate.get().getId().equals(id)) {
                throw new RuntimeException("Un jour férié existe déjà pour cette date");
            }
            existing.setDateFerie(details.getDateFerie());
        }

        return jourFerieRepository.save(existing);
    }

    public void delete(Long id) {
        jourFerieRepository.deleteById(id);
    }
}
