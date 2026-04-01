package com.example.demo.repository.entity;

import java.time.LocalDateTime;
import java.util.List;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name = "tickets")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String acao;

    @Column(nullable = false)
    private String objeto;
    

    @Column(columnDefinition = "TEXT")
    private String detalhes;

    @Column(nullable = false)
    private String status = "ABERTO";

    @Column(nullable = true)
    private String motivo;

    @ManyToOne
    @JoinColumn(name = "criador_id")
    private User criador;

    @ManyToOne
    @JoinColumn(name = "destinatario_id")
    private User destinatario;

    @ManyToOne
    @JoinColumn(name = "responsavel_id")
    private User responsavel;

    @ElementCollection
    @CollectionTable(name = "ticket_observadores", joinColumns = @JoinColumn(name = "ticket_id"))
    @Column(name = "email")
    private List<String> observadores;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getAcao() { return acao; }
    public void setAcao(String acao) { this.acao = acao; }

    public String getObjeto() { return objeto; }
    public void setObjeto(String objeto) { this.objeto = objeto; }

    public String getDetalhes() { return detalhes; }
    public void setDetalhes(String detalhes) { this.detalhes = detalhes; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }

    public User getCriador() { return criador; }
    public void setCriador(User criador) { this.criador = criador; }

    public User getDestinatario() { return destinatario; }
    public void setDestinatario(User destinatario) { this.destinatario = destinatario; }

    public User getResponsavel() { return responsavel; }
    public void setResponsavel(User responsavel) { this.responsavel = responsavel; }

    public List<String> getObservadores() { return observadores; }
    public void setObservadores(List<String> observadores) { this.observadores = observadores; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public Ticket orElseThrow(Object object) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'orElseThrow'");
    }
}