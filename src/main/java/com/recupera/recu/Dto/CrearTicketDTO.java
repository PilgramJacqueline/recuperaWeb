package com.recupera.recu.Dto;


public class CrearTicketDTO {

    private Long usuarioId;
    private String descripcion;
    private String prioridad;

    public CrearTicketDTO() {
    }

    public CrearTicketDTO(Long usuarioId, String descripcion, String prioridad) {
        this.usuarioId = usuarioId;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }
}
