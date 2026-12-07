package com.baozistore.model;

import java.math.BigDecimal;

public class PedidoResposta {

    private Long id;
    private Long clienteId;
    private String clienteNome;
    private Long produtoId;
    private String produtoNome;
    private Integer quantidade;
    private BigDecimal valorTotal;

    public PedidoResposta(Long id, Long clienteId, String clienteNome,
            Long produtoId, String produtoNome,
            Integer quantidade, BigDecimal valorTotal) {

        this.id = id;
        this.clienteId = clienteId;
        this.clienteNome = clienteNome;
        this.produtoId = produtoId;
        this.produtoNome = produtoNome;
        this.quantidade = quantidade;
        this.valorTotal = valorTotal;
    }

    public Long getId() { return id; }
    public Long getClienteId() { return clienteId; }
    public String getClienteNome() { return clienteNome; }
    public Long getProdutoId() { return produtoId; }
    public String getProdutoNome() { return produtoNome; }
    public Integer getQuantidade() { return quantidade; }
    public BigDecimal getValorTotal() { return valorTotal; }
}