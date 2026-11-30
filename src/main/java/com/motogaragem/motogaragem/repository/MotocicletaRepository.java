
package com.motogaragem.motogaragem.repository;

import com.motogaragem.motogaragem.model.Motocicleta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MotocicletaRepository
        extends JpaRepository<Motocicleta, Long> {

}