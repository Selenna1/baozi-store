package br.com.selenna.baozistore.model;
import jakarta.persistence.*;
@Entity
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private Cliente cliente;
    @ManyToOne
    private Produto produto;
    private Integer quantidade;
    public Pedido() {
    }
    public Long getId() {
        return id;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public Produto getProduto() {
        return produto;
    }
    public Integer getQuantidade() {
        return quantidade;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    public void setProduto(Produto produto) {
        this.produto = produto;
    }
    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }
}