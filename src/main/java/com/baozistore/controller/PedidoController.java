
package com.baozistore.controller;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.baozistore.model.Cliente;
import com.baozistore.model.Pedido;
import com.baozistore.model.PedidoResposta;
import com.baozistore.model.Produto;
import com.baozistore.repository.ClienteRepository;
import com.baozistore.repository.PedidoRepository;
import com.baozistore.repository.ProdutoRepository;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
	@Autowired
	private ClienteRepository clienteRepository;
	
    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    // Cadastrar pedido
    @PostMapping
    public ResponseEntity<?> cadastrar(@RequestBody Pedido pedido) {

        // Verifica se a quantidade é válida
        if (pedido.getQuantidade() == null || pedido.getQuantidade() <= 0) {
            return ResponseEntity.badRequest().body("Quantidade invalida. ");
        }
        var produto = produtoRepository.findById(pedido.getProdutoId());
        
        if (produto.isEmpty()) {
        	return ResponseEntity.badRequest().body("Produto nao encontrado. ");
        }
        
        BigDecimal valorTotal = produto.get().getPreco().multiply(BigDecimal.valueOf(pedido.getQuantidade()));
        
        pedido.setValorTotal(valorTotal);
        
        Pedido salvo = pedidoRepository.save(pedido);
        
        return ResponseEntity.ok().body("Pedido realizado com sucesso! Valor total: R$ " + salvo.getValorTotal());      
    }
 // Buscar pedido por ID
    @GetMapping
    public List<PedidoResposta> listarTodos() {

        return pedidoRepository.findAll().stream().map(pedido -> {

            String clienteNome = "Cliente não encontrado";
            String produtoNome = "Produto não encontrado";

            if (pedido.getClienteId() != null) {
                clienteNome = clienteRepository.findById(pedido.getClienteId())
                        .map(Cliente::getNome)
                        .orElse("Cliente não encontrado");
            }

            if (pedido.getProdutoId() != null) {
                produtoNome = produtoRepository.findById(pedido.getProdutoId())
                        .map(Produto::getNome)
                        .orElse("Produto não encontrado");
            }

            return new PedidoResposta(
                    pedido.getId(),
                    pedido.getClienteId(),
                    clienteNome,
                    pedido.getProdutoId(),
                    produtoNome,
                    pedido.getQuantidade(),
                    pedido.getValorTotal()
            );

        }).toList();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<PedidoResposta> buscarPorId(@PathVariable Long id) {

        Optional<Pedido> pedidoOptional = pedidoRepository.findById(id);

        if (pedidoOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Pedido pedido = pedidoOptional.get();

        String clienteNome = "Cliente não encontrado";
        String produtoNome = "Produto não encontrado";

        if (pedido.getClienteId() != null) {
            clienteNome = clienteRepository.findById(pedido.getClienteId())
                    .map(Cliente::getNome)
                    .orElse("Cliente não encontrado");
        }

        if (pedido.getProdutoId() != null) {
            produtoNome = produtoRepository.findById(pedido.getProdutoId())
                    .map(Produto::getNome)
                    .orElse("Produto não encontrado");
        }

        PedidoResposta resposta = new PedidoResposta(
                pedido.getId(),
                pedido.getClienteId(),
                clienteNome,
                pedido.getProdutoId(),
                produtoNome,
                pedido.getQuantidade(),
                pedido.getValorTotal()
        );

        return ResponseEntity.ok(resposta);
    }
    @PutMapping (value = "/{id}")
    public ResponseEntity<?>update(@PathVariable("id")long id, @RequestBody Pedido pedido) {
		return pedidoRepository.findById(id).map(record ->{
			record.setClienteId(pedido.getClienteId());
			record.setProdutoId(pedido.getProdutoId());
			record.setQuantidade(pedido.getQuantidade());
			Pedido update = pedidoRepository.save(record);
			return ResponseEntity.ok().body(update);
		}).orElse(ResponseEntity.notFound().build());
    }

    // Excluir pedido
    @DeleteMapping("/{id}")
    public ResponseEntity<String> excluir(@PathVariable Long id) {
        if (pedidoRepository.existsById(id)) {
            pedidoRepository.deleteById(id);
            return ResponseEntity.ok("Exclusao realizada com sucesso! ");
        }
        return ResponseEntity.notFound().build();
    }
}
