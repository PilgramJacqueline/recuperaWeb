package com.recupera.recu.controller;

import com.recupera.recu.Dto.CrearTicketDTO;
import com.recupera.recu.entity.Ticket;
import com.recupera.recu.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    @Autowired
    private TicketService ticketService;

    @PostMapping
    public ResponseEntity<Object> crearTicket(@RequestBody CrearTicketDTO dto) {
        try {
            Ticket ticket = ticketService.crearTicket(dto.getUsuarioId(), dto.getDescripcion(), dto.getPrioridad());
            return ResponseEntity.status(HttpStatus.CREATED).body(ticket);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{ticketId}/estado")
    public ResponseEntity<Object> actualizarEstadoTicket(@PathVariable Long ticketId) {
        try {
            Ticket ticket = ticketService.actualizarEstadoTicket(ticketId);
            return ResponseEntity.ok(ticket);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{ticketId}/prioridad")
    public ResponseEntity<Object> reasignarPrioridad(@PathVariable Long ticketId, @RequestParam String nuevaPrioridad) {
        try {
            Ticket ticket = ticketService.reasignarPrioridad(ticketId, nuevaPrioridad);
            return ResponseEntity.ok(ticket);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<Object> obtenerTicketsUsuario(@PathVariable Long usuarioId) {
        try {
            List<Ticket> tickets = ticketService.obtenerTicketsUsuario(usuarioId);
            return ResponseEntity.ok(tickets);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
