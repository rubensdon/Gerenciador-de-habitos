package com.br.controlehabitos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.br.controlehabitos.model.Habito;

public interface HabitoRepository extends JpaRepository<Habito, Long> {

}
