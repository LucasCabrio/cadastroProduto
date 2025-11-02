package org.example.model;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
public class Produto implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // NOVO
    @Column(length = 120)
    private String cliente;

    private String descricao;
    private Double preco;

    @Embedded
    private Endereco endereco;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    // NOVO
    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public Double getPreco() { return preco; }
    public void setPreco(Double preco) { this.preco = preco; }

    public Endereco getEndereco() {
        if (endereco == null) endereco = new Endereco();
        return endereco;
    }
    public void setEndereco(Endereco endereco) { this.endereco = endereco; }
}