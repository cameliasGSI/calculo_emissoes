package com.emissions.calculo_emissoes.domain.model;
import java.util.UUID;

public class User {
    private final UUID idUser;
    private final UUID userPublicId;
    private final UUID idPlataforma;
    private final String idUserExterno;
    
    public User(UUID idUser, UUID userPublicId, UUID idPlataforma, String idUserExterno) {
        this.idUser = idUser;
        this.userPublicId = userPublicId;
        this.idPlataforma = idPlataforma;
        this.idUserExterno = idUserExterno;
    }
    
    // Getters
    public UUID getIdUser() { return idUser; }
    public UUID getUserPublicId() { return userPublicId; }
    public UUID getIdPlataforma() { return idPlataforma; }
    public String getIdUserExterno() { return idUserExterno; }
}