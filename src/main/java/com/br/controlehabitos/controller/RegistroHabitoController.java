package com.br.controlehabitos.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.br.Exception.ResourceNotFoundException;
import com.br.controlehabitos.model.RegistroHabito;
import com.br.controlehabitos.repository.RegistroHabitoRepository;

import org.springframework.data.domain.Sort;

@RestController
@RequestMapping("/cregistro")
@CrossOrigin(origins="*")
public class RegistroHabitoController {
//conecta no repositorio
	@Autowired
	private RegistroHabitoRepository registrorep;
	
	// LISTAR
	@GetMapping("/registro")
	public List<RegistroHabito> listar(){
		return this.registrorep.findAll(Sort.by(Sort.Direction.DESC, "id"));
	}

	// CONSULTAR POR ID
	@GetMapping("/registro/{id}")
	public ResponseEntity<RegistroHabito> consultar(@PathVariable Long id){
		
		RegistroHabito registro = registrorep.findById(id).orElseThrow(() ->
			new ResourceNotFoundException("Registro nao encontrado."));
				
		return ResponseEntity.ok(registro);
	}
	
	// INSERIR
	@PostMapping("/registro")
	public RegistroHabito incluir(@RequestBody RegistroHabito registro){
		return registrorep.save(registro);
	}
	
	// EXCLUIR
	@DeleteMapping("/registro/{id}")
	public ResponseEntity<Map<String,Boolean>> excluir(@PathVariable Long id){
		
		RegistroHabito registro = registrorep.findById(id).orElseThrow(() ->
			new ResourceNotFoundException("Registro nao encontrado."));
		
		registrorep.delete(registro);
		
		Map<String, Boolean> resposta = new HashMap<>();
		resposta.put("Registro excluido!", true);
		
		return ResponseEntity.ok(resposta);
	}
	
	// ALTERAR
	@PutMapping("/registro/{id}")
	public ResponseEntity<RegistroHabito> alterar(@PathVariable Long id, @RequestBody RegistroHabito registro) {
		
		RegistroHabito registroConsultado = registrorep.findById(id).orElseThrow(() ->
			new ResourceNotFoundException("Registro nao encontrado."));
		
		registroConsultado.setData(registro.getData());
		registroConsultado.setConcluido(registro.getConcluido());
		registroConsultado.setObservacao(registro.getObservacao());
		registroConsultado.setStreak(registro.getStreak());
		registroConsultado.setDuracaoMinutos(registro.getDuracaoMinutos());
		registroConsultado.setHabito(registro.getHabito());

		RegistroHabito atualizado = registrorep.save(registroConsultado);
			
		return ResponseEntity.ok(atualizado);
	}
}