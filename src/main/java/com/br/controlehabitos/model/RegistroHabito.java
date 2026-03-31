package com.br.controlehabitos.model;

import java.time.LocalDate;

import jakarta.persistence.GenerationType;
import jakarta.persistence.*;
@Entity
public class RegistroHabito {
	
	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private Long id;
	private LocalDate data;
	private Boolean concluido;
	private String observacao;
	private Integer streak;
	private Double  duracaoMinutos;
	
	@ManyToOne
	@JoinColumn(name = "habito_id")//linka o registro ao habito
	private Habito habito;
	
	
	public RegistroHabito(){
		
	}
	

	public RegistroHabito(Long id, LocalDate data, Boolean concluido, String observacao, Integer streak,
			Double duracaoMinutos, Habito habito) {
		super();
		this.id = id;
		this.data = data;
		this.concluido = concluido;
		this.observacao = observacao;
		this.streak = streak;
		this.duracaoMinutos = duracaoMinutos;
		this.habito = habito;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public LocalDate getData() {
		return data;
	}


	public void setData(LocalDate data) {
		this.data = data;
	}


	public Boolean getConcluido() {
		return concluido;
	}


	public void setConcluido(Boolean concluido) {
		this.concluido = concluido;
	}


	public String getObservacao() {
		return observacao;
	}


	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}


	public Integer getStreak() {
		return streak;
	}


	public void setStreak(Integer streak) {
		this.streak = streak;
	}


	public Double getDuracaoMinutos() {
		return duracaoMinutos;
	}


	public void setDuracaoMinutos(Double duracaoMinutos) {
		this.duracaoMinutos = duracaoMinutos;
	}


	public Habito getHabito() {
		return habito;
	}


	public void setHabito(Habito habito) {
		this.habito = habito;
	}

	
	
}
