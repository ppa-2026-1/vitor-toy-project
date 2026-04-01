package com.example.demo.model;

import java.util.Optional;
import org.springframework.stereotype.Service;
import com.example.demo.model.dto.NewTicketDTO;
import com.example.demo.model.dto.TicketStatusUpdateDTO;
import com.example.demo.repository.TicketRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.entity.Ticket;
import com.example.demo.repository.entity.User;
import jakarta.transaction.Transactional;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;

    public TicketService(TicketRepository ticketRepository, UserRepository userRepository) {
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public void create(NewTicketDTO dto) {
        // Verificação de segurança para não dar erro 500
        if (dto.action() == null || dto.creatorId() == null) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.BAD_REQUEST, "Dados obrigatórios faltando no JSON");
        }

        Ticket ticket = new Ticket();

        // Note que usamos dto.action() em vez de dto.getAcao()
        ticket.setAcao(dto.action());
        ticket.setObjeto(dto.object());
        ticket.setDetalhes(dto.details());
        ticket.setObservadores(dto.observers());
        ticket.setStatus("ABERTO");

        // Busca o criador usando o ID que veio do JSON
        User criador = userRepository.findById(dto.creatorId())
                .orElseThrow(() -> new RuntimeException("Usuário criador não encontrado ID: " + dto.creatorId()));

        ticket.setCriador(criador);

        // Regra do destinatário (Assignee)
        if (dto.assigneeId() == null) {
            ticket.setDestinatario(criador);
        } else {
            User destinatario = userRepository.findById(dto.assigneeId()).orElse(criador);
            ticket.setDestinatario(destinatario);
        }

        ticketRepository.save(ticket);
    }

    @Transactional
    public void updateStatus(Integer id, TicketStatusUpdateDTO dto) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket não encontrado"));

        ticket.setStatus(dto.status());

        if ("EM_ANDAMENTO".equalsIgnoreCase(dto.status())) {
            if (dto.responsibleId() == null) {
                throw new RuntimeException("ID do responsável é obrigatório para este status");
            }
            User resp = userRepository.findById(dto.responsibleId())
                    .orElseThrow(() -> new RuntimeException("Responsável inexistente"));
            ticket.setResponsavel(resp);
        }

        if ("CANCELADO".equalsIgnoreCase(dto.status())) {
            if (dto.reason() == null || dto.reason().isBlank()) {
                throw new RuntimeException("Motivo obrigatório para cancelamento");
            }
            ticket.setMotivo(dto.reason());
        }

        ticketRepository.save(ticket);
    }
}