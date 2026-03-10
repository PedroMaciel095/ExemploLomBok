package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Usuario;
import com.example.demo.service.UsuarioService;

@RestController
@RequestMapping ("/usuarios")

public class UsuarioController {
	
	@Autowired
	private UsuarioService service;
	
	@GetMapping
	public List<Usuario> listar(){
		return service.listar();
	}
	
	@PostMapping
	public Usuario salvar(@RequestBody Usuario usuario) {
		return service.salvar(usuario);
	}
	
	@GetMapping("/{id}")
	public Usuario buscar (@PathVariable Long id) {
		return service.buscarPorId(id);
	}
	@DeleteMapping("/{id}")
	public void deletar (@PathVariable Long id) {
		service.deletar(id);
	}

}
