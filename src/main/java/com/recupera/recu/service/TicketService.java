package com.recupera.recu.service;

import com.recupera.recu.entity.Ticket;
import com.recupera.recu.entity.Usuario;
import com.recupera.recu.repository.TicketRepository;
import com.recupera.recu.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Ticket crearTicket(Long usuarioId, String descripcion, String prioridad) {
        // validar que el usuario este activo
        Usuario usuario = usuarioRepository.findById(usuarioId).orElse(null);
        if (usuario == null || !usuario.getActivo()) {
            throw new IllegalArgumentException("El usuario no existe o no estaa activo");
        }

        // validar que la descripcion no se encutra vacia
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException("La descripcion no puede estar vacía");
        }

        // crear el tiket en estado abierto
        Ticket ticket = new Ticket(descripcion, usuario);

        // asignacion de la priotidad
        try {
            ticket.setPrioridad(Ticket.PrioridadTicket.valueOf(prioridad.toUpperCase()));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Prioridad invalida los Valores permitidos: BAJA, MEDIA, ALTA");
        }

        return ticketRepository.save(ticket);
    }

    public Ticket actualizarEstadoTicket(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId).orElse(null);
        if (ticket == null) {
            throw new IllegalArgumentException("El ticket no existe");
        }

        Ticket.EstadoTicket estadoActual = ticket.getEstado();

        // si esta cerrado no se puede modificar
        if (estadoActual == Ticket.EstadoTicket.CERRADO) {
            throw new IllegalArgumentException("El ticket esta cerrado y no puede ser modificado");
        }

        // cambiar estado de forma secuencial
        if (estadoActual == Ticket.EstadoTicket.ABIERTO) {
            ticket.setEstado(Ticket.EstadoTicket.EN_PROCESO);
        } else if (estadoActual == Ticket.EstadoTicket.EN_PROCESO) {
            ticket.setEstado(Ticket.EstadoTicket.CERRADO);
        }

        return ticketRepository.save(ticket);
    }

    public Ticket reasignarPrioridad(Long ticketId, String nuevaPrioridad) {
        Ticket ticket = ticketRepository.findById(ticketId).orElse(null);
        if (ticket == null) {
            throw new IllegalArgumentException("El ticket no existe");
        }

        // Validar que el ticket no este cerrado
        if (ticket.getEstado() == Ticket.EstadoTicket.CERRADO) {
            throw new IllegalArgumentException("No se puede cambiar la prioridad de un ticket cerrado");
        }

        // permitir el cambio de prioridad
        try {
            ticket.setPrioridad(Ticket.PrioridadTicket.valueOf(nuevaPrioridad.toUpperCase()));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Prioridad invalida los Valores permitidos: BAJA, MEDIA, ALTA");
        }

        return ticketRepository.save(ticket);
    }

    public List<Ticket> obtenerTicketsUsuario(Long usuarioId) {
        Usuario usuario = usuarioRepository.findById(usuarioId).orElse(null);
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no existe");
        }

        // Listar tickets del usuario
        return ticketRepository.findByUsuario(usuario);
    }
}
