package com.iconmm.apirestful.controller;


import com.iconmm.apirestful.entity.Baja;
import com.iconmm.apirestful.entity.Notificacion;
import com.iconmm.apirestful.service.NotificacionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/notificacion")
public class NotificacionController {
    private NotificacionService notificacionService;

    public NotificacionController(NotificacionService notificacionService) {
        this.notificacionService = notificacionService;
    }
    @PostMapping("/notificacion")
    public Notificacion create (@RequestBody Notificacion notificacion ){
        return notificacionService.create(notificacion);
    }
    @GetMapping("/notificaciones")
    public List<Notificacion> findAll () {return notificacionService.findAll();}

    @GetMapping("/notificacion/{id_notificacion}")
    public Notificacion findById (@PathVariable Long id_notificacion){
        return notificacionService.findById(id_notificacion);
    }

    @PutMapping
    public Notificacion update (@RequestBody  Notificacion notificacion){
        Notificacion notificacionDB = notificacionService.findById(notificacion.getId_notificacion());
        notificacionDB.setFecha_notificacion(notificacion.getFecha_notificacion());

        notificacionDB.setId_notificacion(notificacion.getId_notificacion());
        return notificacionService.update( notificacionDB);
    }

    @DeleteMapping("/{id_notificacion}")
    public void deleteById (@PathVariable Long id_notificacion){
        notificacionService.deleteById(id_notificacion);
    }
}
