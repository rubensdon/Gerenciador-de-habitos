package com.br.controlehabitos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.br.controlehabitos.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

}