package com.iconmm.apirestful.service;

import com.iconmm.apirestful.entity.Baja;
import com.iconmm.apirestful.entity.Notificacion;
import com.iconmm.apirestful.entity.Trabajador;
import com.iconmm.apirestful.repository.BajaRepository;
import com.iconmm.apirestful.repository.NotificacionRepository;
import com.iconmm.apirestful.repository.TrabajadorRepository;
import org.springframework.stereotype.Service;


import java.util.List;
@Service
public class NotificacionService {

    private NotificacionRepository notificacionRepository;

    private TrabajadorRepository trabajadorRepository;
    private BajaRepository bajaRepository;

    public NotificacionService(NotificacionRepository notificacionRepository,
                               TrabajadorRepository trabajadorRepository,
                               BajaRepository bajaRepository) {
        this.notificacionRepository = notificacionRepository;
        this.trabajadorRepository = trabajadorRepository;
        this.bajaRepository = bajaRepository;
    }

    public Notificacion create (Notificacion notificacion){
        if (notificacion.getTrabajador() == null || notificacion.getTrabajador().getId_trabajador() == null) {
            throw new IllegalArgumentException("El trabajador o su ID es nulo");
        }


        Long idTrabajador = notificacion.getTrabajador().getId_trabajador();

        Trabajador trabajador = trabajadorRepository.findById(idTrabajador)
                .orElseThrow(() -> new RuntimeException("Trabajador no encontrado"));

        notificacion.setTrabajador(trabajador);

        Long idBaja = notificacion.getBaja().getId_baja();
        Baja baja = bajaRepository.findById(idBaja)
                .orElseThrow(() -> new RuntimeException("Baja no encontrada"));

        notificacion.setBaja(baja);



        return notificacionRepository.save(notificacion);
    }

    public Notificacion findById(Long id_notificacion){
        return notificacionRepository.findById(id_notificacion).get();
    }

    public List<Notificacion> findAll(){
        return notificacionRepository.findAll();
    }

    public void deleteById (Long id_notificacion){
        notificacionRepository.deleteById(id_notificacion);
    }

    public Notificacion update(Notificacion notificacion){
        return notificacionRepository.save(notificacion);
    }
}
