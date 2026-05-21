package com.example.meteorologia.repository;

import com.example.meteorologia.model.RegistroMeteorologico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RegistroMeteorologicoRepository extends JpaRepository<RegistroMeteorologico, Long> {

    List<RegistroMeteorologico> findByCidadeIgnoreCase(String cidade);

    List<RegistroMeteorologico> findByPaisIgnoreCase(String pais);

    List<RegistroMeteorologico> findByTemperaturaBetween(Double min, Double max);

    List<RegistroMeteorologico> findByCondicaoClimaIgnoreCase(String condicaoClima);

    boolean existsByCidadeIgnoreCaseAndPaisIgnoreCase(String cidade, String pais);
}
