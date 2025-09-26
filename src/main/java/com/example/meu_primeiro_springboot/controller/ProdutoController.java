package com.example.meu_primeiro_springboot.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.meu_primeiro_springboot.model.Produto;
import com.example.meu_primeiro_springboot.service.ProdutoService;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {
	
	private final ProdutoService produtoService;

	public ProdutoController(ProdutoService produtoService) {
		this.produtoService = produtoService;
	}
	
	
	@GetMapping
	public List<Produto> listarProdutos() {
		return produtoService.listarProdutos();
	}
	
	
//	@GetMapping("/{id}")
//	public ResponseEntity<Produto> buscarProduto(@PathVariable Long id) {
//		return produtoService.buscarPorId(id)
//				.map(ResponseEntity::ok)
//				.orElse(ResponseEntity.notFound().build());
//	}
	
	
	// antes retornava um Optional e agora retorna um produto; então nao pode
	// mais usar o .map()
//	@GetMapping("/{id}")
//	public ResponseEntity<?> buscarProduto(@PathVariable Long id) { // ? = porque retorna ReponseEntity de tipos diferentes
//		try {
//			Produto produto = produtoService.buscarPorId(id);
//			return ResponseEntity.ok(produto);
//			
//		} catch (RecursoNaoEncontradoException e) {
//			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
//		}
//		
//	}
//	
	
	// agora tem tratamento personalizado das exceptions e ficou assim
	@GetMapping("/{id}")
	public ResponseEntity<?> buscarProduto(@PathVariable Long id) { // ? = porque retorna ReponseEntity de tipos diferentes
		Produto produto = produtoService.buscarPorId(id);
		return ResponseEntity.ok(produto);
		
	}
	
	
	@PostMapping
	public Produto criarProduto(@RequestBody Produto produto) {
		return produtoService.salvarProduto(produto);
		
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletarProduto(@PathVariable Long id) {
		produtoService.deletarProduto(id);
		return ResponseEntity.noContent().build();
	}
	
	

}
