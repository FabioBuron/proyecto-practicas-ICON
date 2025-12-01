package com.iconmm.apirestful.service;

import com.iconmm.apirestful.entity.Baja;

import com.iconmm.apirestful.entity.Notificacion;
import com.iconmm.apirestful.entity.Trabajador;
import com.iconmm.apirestful.repository.BajaRepository;
import com.iconmm.apirestful.repository.TrabajadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
public class BajaService {
@Autowired
private  EmailSenderService emailSenderService;

@Autowired
private NotificacionService notificacionService;

    private BajaRepository bajaRepository;
    private TrabajadorRepository trabajadorRepository;



    public BajaService(BajaRepository bajaRepository, TrabajadorRepository trabajadorRepository) {
        this.bajaRepository = bajaRepository;
        this.trabajadorRepository = trabajadorRepository;
    }




    public Baja create(Baja baja) {
        Trabajador trabajadorDatos = trabajadorRepository.findByNombreAndApellido1AndApellido2(baja.getTrabajador().getNombre(), baja.getTrabajador().getApellido1(),baja.getTrabajador().getApellido2());

        if(trabajadorDatos==null){
        throw new RuntimeException("No se ha encontrado ningún trabajador con estos datos");
    }
        List <Baja> bajasList = findAll();
        for (Baja bajaComparator : bajasList ){
            if(trabajadorDatos.getId_trabajador().equals(bajaComparator.getTrabajador().getId_trabajador())){

                throw new RuntimeException("Trabajador en proceso de baja : Por favor, elimine la baja existente");
            }
        }

        baja.setTrabajador(trabajadorDatos);
        Baja bajaGuardada = bajaRepository.save(baja);


        bajaRepository.flush();

        Notificacion notificacion = new Notificacion();
        notificacion.setFecha_notificacion(LocalDateTime.now());
        notificacion.setBaja(bajaGuardada);
        notificacion.setTrabajador(bajaGuardada.getTrabajador());
        notificacionService.create(notificacion);

        emailSenderService.sendEmail("fabioconefe@gmail.com","Nueva baja","Nueva baja del trabajador: "+baja.getTrabajador().getNombre() +" "+baja.getTrabajador().getApellido1()+" "+baja.getTrabajador().getApellido2()
        + " por el siguiente motivo: "+ baja.getMotivo()+"\nLa baja inicia el dia "+baja.getFecha_inicio()+ " y finaliza el dia "+baja.getFecha_fin());
        return bajaGuardada;
    }


    public List<Baja> findAll(){
       return bajaRepository.findAll();
    }
    public Baja findById(Long id_baja){
        return bajaRepository.findById(id_baja).get();
    }
    public void deleteById (Long id_baja){
        bajaRepository.deleteById(id_baja);
    }
    public Baja update(Baja baja) {
        Baja bajaExistente = bajaRepository.findById(baja.getId_baja())
                .orElseThrow(() -> new RuntimeException("No se ha encontrado la baja"));

        Trabajador trabajador = trabajadorRepository.findByNombreAndApellido1AndApellido2(baja.getTrabajador().getNombre(),baja.getTrabajador().getApellido1(),baja.getTrabajador().getApellido2());
        if (trabajador == null) {
            throw new RuntimeException("No se ha encontrado ningún trabajador con esos datos");
        }
        bajaExistente.setTrabajador(trabajador);
        bajaExistente.setFecha_inicio(baja.getFecha_inicio());
        bajaExistente.setFecha_fin(baja.getFecha_fin());
        bajaExistente.setMotivo(baja.getMotivo());

        return bajaRepository.save(bajaExistente);
    }}