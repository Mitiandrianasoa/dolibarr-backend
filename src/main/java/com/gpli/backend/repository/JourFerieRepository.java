package com.gpli.backend.repository;

import com.gpli.backend.entity.JourFerie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface JourFerieRepository extends JpaRepository<JourFerie, Long> {

    List<JourFerie> findAllByOrderByDateFerieAsc();

    Optional<JourFerie> findByDateFerie(LocalDate dateFerie);
}
