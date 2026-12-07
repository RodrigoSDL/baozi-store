
package com.baozistore.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.baozistore.model.Produto;
import com.baozistore.repository.ProdutoRepository;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoRepository repository;

    @PostMapping
    public ResponseEntity<?> cadastrar(@RequestBody Produto produto) {
    	if (repository.existsByNome(produto.getNome())) {
    		return ResponseEntity.badRequest().body("Produto ja cadastrado");   		
    	}
    	Produto salvo = repository.save(produto);
    	return ResponseEntity.ok().body("Produto cadastrado com sucesso! " + salvo.getNome());
    }

    @GetMapping
    public List<Produto> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscar(@PathVariable Long id) {
        Optional<Produto> produto = repository.findById(id);

        if (produto.isPresent()) {
            return ResponseEntity.ok(produto.get());
        }

        return ResponseEntity.notFound().build();
    }
    @PutMapping (value = "/{id}")
    public ResponseEntity<?>update(@PathVariable("id")long id, @RequestBody Produto produto) {
		return repository.findById(id).map(record ->{
			record.setNome(produto.getNome());
			record.setPreco(produto.getPreco());
			record.setEstoque(produto.getEstoque());
			Produto update = repository.save(record);
			return ResponseEntity.ok().body(update);
		}).orElse(ResponseEntity.notFound().build());
		
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> excluir(@PathVariable Long id) {

        if (repository.existsById(id)) {
            return ResponseEntity.ok("Pedido Excluido com sucesso! ");
        }

        repository.deleteById(id);
        return ResponseEntity.notFound().build();
    }
}
