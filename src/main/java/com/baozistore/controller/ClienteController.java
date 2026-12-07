
package com.baozistore.controller;
import com.baozistore.model.Cliente;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.baozistore.repository.ClienteRepository;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

   
    @Autowired
    private ClienteRepository clienteRepository;

    @PostMapping
    public ResponseEntity<?> cadastrar(@RequestBody Cliente cliente) 
    {
    	if (clienteRepository.existsByNome(cliente.getNome())) {
    	    return ResponseEntity.badRequest().body("Cliente já cadastrado.");
    	}    	
    	Cliente salvo = clienteRepository.save(cliente);
    	return ResponseEntity.ok().body("Cliente cadastrado com sucesso! " + salvo.getNome());
    }
    @GetMapping
    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscar(@PathVariable Long id) {
        Optional<Cliente> cliente = clienteRepository.findById(id);

        if (cliente.isPresent()) {
            return ResponseEntity.ok(cliente.get());
        }

        return ResponseEntity.notFound().build();
    }
    
    @PutMapping (value = "/{id}")
    public ResponseEntity<?>update(@PathVariable("id")long id, @RequestBody Cliente cliente) {
		return clienteRepository.findById(id).map(record ->{
			record.setNome(cliente.getNome());
			record.setClienteDesde(cliente.getClienteDesde());
			Cliente update = clienteRepository.save(record);
			return ResponseEntity.ok().body(update);
		}).orElse(ResponseEntity.notFound().build());
    	
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> excluir(@PathVariable Long id) {

        if (!clienteRepository.existsById(id)) {
            return ResponseEntity.ok("Cliente excluido do sistema! ");
        }

        clienteRepository.deleteById(id);
        return ResponseEntity.notFound().build();
    }
}
