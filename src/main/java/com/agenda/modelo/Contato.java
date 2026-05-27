package com.agenda.modelo;

//JAVABEAN --> atributos privados, gets e sets, construtor vazio, toString

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name = "contatos")
public class Contato {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(nullable = false)
    private String nome;
    @Column(unique = true)
    private String email;

    @OneToMany(mappedBy = "contato", cascade = CascadeType.ALL)
    private List<Endereco> enderecos = new ArrayList();

    public Contato() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Endereco> getEnderecos() {
        return enderecos;
    }

    public void setEnderecos(List<Endereco> enderecos) {
        this.enderecos = enderecos;

    }

    public void adicionarEndereco(Endereco endereco){
        enderecos.add(endereco);
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "Contato{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", email=" + email +
                ", enderecos=" + enderecos +
                '}';
    }
}
