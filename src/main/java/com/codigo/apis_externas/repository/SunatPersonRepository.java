package com.codigo.apis_externas.repository;

import com.codigo.apis_externas.model.SunatPerson;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SunatPersonRepository extends JpaRepository<SunatPerson, Long> {
    Optional<SunatPerson> findByNumeroDocumento(String numeroDocumento);

}
