package com.bn.springTeste.models;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table (name = "tb_cliente")
public class ClienteModel {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    private String cliente;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn (name = "cliente_id")

    private List<ProdutoModel> produtos;

    public ClienteModel() {

    }

    public ClienteModel(String cliente, List <ProdutoModel> produtos) {
        this.cliente = cliente;
        this.produtos = produtos;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public List<ProdutoModel> getProdutos() {
        return produtos;
    }

    public void setProdutos(List<ProdutoModel> produtos) {
        this.produtos = produtos;
    }
}
