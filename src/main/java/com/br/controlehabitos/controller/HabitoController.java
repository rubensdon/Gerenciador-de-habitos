package com.br.controlehabitos.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.br.Exception.ResourceNotFoundException;
import com.br.controlehabitos.model.Habito;
import com.br.controlehabitos.repository.HabitoRepository;

import org.springframework.data.domain.Sort;

@RestController
@RequestMapping("/chabito")
@CrossOrigin(origins="*")
public class HabitoController {

	@Autowired
	private HabitoRepository habitorep;
	
	// LISTAR
	@GetMapping("/habito")
	public List<Habito> listar(){
		return this.habitorep.findAll(Sort.by(Sort.Direction.DESC, "id"));
	}

	// CONSULTAR POR ID
	@GetMapping("/habito/{id}")
	public ResponseEntity<Habito> consultar(@PathVariable Long id){
		
		Habito habito = habitorep.findById(id).orElseThrow(() ->
			new ResourceNotFoundException("Habito não encontrado."));
				
		return ResponseEntity.ok(habito);
	}
	
	// INSERIR
	@PostMapping("/habito")
	public Habito incluir(@RequestBody Habito habito){
		return habitorep.save(habito);
	}
	
	// EXCLUIR
	@DeleteMapping("/habito/{id}")
	public ResponseEntity<Map<String,Boolean>> excluir(@PathVariable Long id){
		
		Habito habito = habitorep.findById(id).orElseThrow(() ->
			new ResourceNotFoundException("Habito nao encontrado."));
		
		habitorep.delete(habito);
		
		Map<String, Boolean> resposta = new HashMap<>();
		resposta.put("Habito excluido!", true);
		
		return ResponseEntity.ok(resposta);
	}
	
	// ALTERAR
	@PutMapping("/habito/{id}")
	public ResponseEntity<Habito> alterar(@PathVariable Long id, @RequestBody Habito habito) {
		
		Habito habitoConsultado = habitorep.findById(id).orElseThrow(() ->
			new ResourceNotFoundException("Habito nao encontrado."));
		
		habitoConsultado.setNome(habito.getNome());
		habitoConsultado.setDescricao(habito.getDescricao());
		habitoConsultado.setMeta(habito.getMeta());
		habitoConsultado.setAtivo(habito.getAtivo());
		habitoConsultado.setDataCriacao(habito.getDataCriacao());
		habitoConsultado.setUsuario(habito.getUsuario());

		Habito atualizado = habitorep.save(habitoConsultado);
			
		return ResponseEntity.ok(atualizado);
	}
}