package com.emissions.calculo_emissoes.domain.model;
import java.util.UUID;

public class PlataformaCliente {
    private final UUID idPlataforma;
    private String nome;
    private String estado;
    private String role;
    
    public PlataformaCliente(UUID idPlataforma, String nome, String estado, String role) {
        this.idPlataforma = idPlataforma;
        this.nome = nome;
        this.estado = estado;
        this.role = role;
    }
    
    public boolean isAtivo() {
        return "ATIVO".equals(estado);
    }
    
    public boolean isAdmin() {
        return "ADMIN".equals(role);
    }
    
    // Getters
    public UUID getIdPlataforma() { return idPlataforma; }
    public String getNome() { return nome; }
    public String getEstado() { return estado; }
    public String getRole() { return role; }
}