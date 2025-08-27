package cz.jirka.osobaAplikace.repository;


import cz.jirka.osobaAplikace.model.Osoba;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OsobaRepository extends JpaRepository<Osoba, Long> {
}

