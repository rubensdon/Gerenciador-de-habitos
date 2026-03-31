package com.br.controlehabitos.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.br.Exception.ResourceNotFoundException;
import com.br.controlehabitos.model.Usuario;
import com.br.controlehabitos.repository.UsuarioRepository;

import org.springframework.data.domain.Sort;

@RestController
@RequestMapping("/cusuario")
@CrossOrigin(origins="*")

public class UsuarioController {

	@Autowired
	private UsuarioRepository usuariorep;
	
	@GetMapping("/usuario")
	public List<Usuario> listar(){
		
		return this.usuariorep.findAll(Sort.by(Sort.Direction.DESC, "id"));
	}
	@GetMapping("/usuario/{id}")
	public ResponseEntity <Usuario> consultar(@PathVariable Long id){
		
		Usuario user = usuariorep.findById(id).orElseThrow(()->
		new ResourceNotFoundException("Usuario não encontrado."));
				
		return ResponseEntity.ok(user);

		
		
	}
	
	@PostMapping("/usuario")
	public Usuario incluir(@RequestBody Usuario usuario){
		return usuariorep.save(usuario);

	}
	
	
	@DeleteMapping("/usuario/{id}")
	public ResponseEntity<Map<String,Boolean>> excluir(@PathVariable long id){
		
		Usuario user = usuariorep.findById(id).orElseThrow(()->
		new ResourceNotFoundException("Usuario nao encontrado."));
		
		usuariorep.delete(user);
		
		Map<String, Boolean> resposta = new HashMap<>();
		resposta.put("Usuario Excluido!", true);
		return ResponseEntity.ok(resposta);
	}
	
	
	@PutMapping("/usuario/{id}")
	public ResponseEntity<Usuario> alterar(@PathVariable Long id, @RequestBody Usuario usuario) {
		
		Usuario user = usuariorep.findById(id).orElseThrow(()->
		new ResourceNotFoundException("usuario nao encontrado."));
		
		user.setNome(usuario.getNome());
		user.setSenha(usuario.getSenha());
		user.setAtivo(usuario.getAtivo());
		user.setDataCadastro(usuario.getDataCadastro());
		user.setUltimoLogin(usuario.getUltimoLogin());
		user.setStreak(usuario.getStreak());






		

		Usuario atualizado = usuariorep.save(user);
			
		return ResponseEntity.ok(atualizado);
	}
	
}
