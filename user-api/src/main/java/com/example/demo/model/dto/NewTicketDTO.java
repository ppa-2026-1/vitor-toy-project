package com.example.demo.model.dto;

import java.util.List;

public record NewTicketDTO(
    String action,
    String object,
    String details,
    Integer creatorId,    // <--- O nome aqui TEM que ser igual ao do JSON
    Integer assigneeId,
    List<String> observers
) {}