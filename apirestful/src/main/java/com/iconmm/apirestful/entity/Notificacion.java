package com.iconmm.apirestful.entity;

import jakarta.persistence.*;


import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "notificaciones")
public class Notificacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_notificacion;

    private LocalDateTime fecha_notificacion;


    @ManyToOne
    @JoinColumn(name="id_baja", nullable = false)
    private Baja baja;

    @ManyToOne
    @JoinColumn(name = "id_trabajador", nullable = false)
    private Trabajador trabajador;


    public Notificacion() {
    }

    public Long getId_notificacion() {
        return id_notificacion;
    }

    public void setId_notificacion(Long id_notificacion) {
        this.id_notificacion = id_notificacion;
    }

    public LocalDateTime getFecha_notificacion() {
        return fecha_notificacion;
    }

    public void setFecha_notificacion(LocalDateTime fecha_notificacion) {
        this.fecha_notificacion = fecha_notificacion;
    }



    public Baja getBaja() {
        return baja;
    }

    public void setBaja(Baja baja) {
        this.baja = baja;
    }



    public Trabajador getTrabajador() {
        return trabajador;
    }

    public void setTrabajador(Trabajador trabajador) {
        this.trabajador = trabajador;
    }




}
