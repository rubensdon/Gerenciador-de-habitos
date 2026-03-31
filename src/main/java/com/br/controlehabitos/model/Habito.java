package com.br.controlehabitos.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;
@Entity
public class Habito {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY )
	private Long id;
	
	@Column(nullable=false)//o habito precisa ter um nome para ser criado
	private String nome;
	private String descricao;
	private Integer meta;
	private Boolean ativo;
	private LocalDate dataCriacao;
	 @PrePersist
	    public void prePersist() {
	        this.dataCriacao = LocalDate.now();
	        
	    }
	

	@ManyToOne
	@JoinColumn(name="usuario_id")//e cria uma chave estrangeira para linkar o habito ao usuario
	private Usuario usuario;

	public Habito() {}//construtor vazio obrigatorio

	public Habito(Long id, String nome, String descricao, Integer meta, Boolean ativo, LocalDate dataCriacao,
			Usuario usuario) {
		super();
		this.id = id;
		this.nome = nome;
		this.descricao = descricao;
		this.meta = meta;
		this.ativo = ativo;
		this.dataCriacao = dataCriacao;
		this.usuario = usuario;
	}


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


	public String getDescricao() {
		return descricao;
	}


	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}


	public Integer getMeta() {
		return meta;
	}


	public void setMeta(Integer meta) {
		this.meta = meta;
	}


	public Boolean getAtivo() {
		return ativo;
	}


	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}


	public LocalDate getDataCriacao() {
		return dataCriacao;
	}


	public void setDataCriacao(LocalDate dataCriacao) {
		this.dataCriacao = dataCriacao;
	}


	public Usuario getUsuario() {
		return usuario;
	}


	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}
	
	
}
