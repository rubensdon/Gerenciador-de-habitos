package com.br.controlehabitos.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.*;

@Entity
public class Usuario {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)//gera o valor do id automatico
	private Long id;
	@Column(nullable = false,unique = true)

	private String nome;
	@Column(nullable = false)//campo obrigatorio
	private String senha;
	private Boolean ativo;
	private LocalDate dataCadastro;
	//ultima login do usuario para usar no streak
	private LocalDateTime ultimoLogin;
	//dias consecutivos q o usuario fez seu habito
	private Integer streak;
	

	    @PrePersist
	    public void prePersist() {
	        this.dataCadastro = LocalDate.now();
	        this.ultimoLogin = LocalDateTime.now();
	    }

	    @PreUpdate
	    public void preUpdate() {
	        this.ultimoLogin = LocalDateTime.now();
	    }
	
	
	//construtores
	
	public Usuario() {
	
	}
	
	
	public Usuario(Long id, String nome, String senha, Boolean ativo, LocalDate dataCadastro, LocalDateTime ultimoLogin,
			Integer streak) {
		super();
		this.id = id;
		this.nome = nome;
		this.senha = senha;
		this.ativo = ativo;
		this.dataCadastro = dataCadastro;
		this.ultimoLogin = ultimoLogin;
		this.streak = streak;
	}
	
	
	//getters e setters
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getSenha() {
		return senha;
	}
	public void setSenha(String senha) {
		this.senha = senha;
	}
	public Boolean getAtivo() {
		return ativo;
	}
	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}
	public LocalDate getDataCadastro() {
		return dataCadastro;
	}
	public void setDataCadastro(LocalDate dataCadastro) {
		this.dataCadastro = dataCadastro;
	}
	public LocalDateTime getUltimoLogin() {
		return ultimoLogin;
	}
	public void setUltimoLogin(LocalDateTime ultimoLogin) {
		this.ultimoLogin = ultimoLogin;
	}
	public Integer getStreak() {
		return streak;
	}
	public void setStreak(Integer streak) {
		this.streak = streak;
	}
	
	

}
