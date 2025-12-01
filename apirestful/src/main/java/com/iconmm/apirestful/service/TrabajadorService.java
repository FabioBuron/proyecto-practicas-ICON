package com.iconmm.apirestful.service;

import com.iconmm.apirestful.entity.Trabajador;
import com.iconmm.apirestful.repository.TrabajadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrabajadorService {
    private TrabajadorRepository trabajadorRepository;

    public TrabajadorService(TrabajadorRepository trabajadorRepository) {
        this.trabajadorRepository = trabajadorRepository;
    }

    public Trabajador create (Trabajador trabajador){
        return trabajadorRepository.save(trabajador);
    }

    public Trabajador findById(Long id_trabajador){
        return trabajadorRepository.findById(id_trabajador).get();
    }
    public Trabajador findByDatos (String nombre, String apellido1, String apellido2){
        return trabajadorRepository.findByNombreAndApellido1AndApellido2(nombre,apellido1, apellido2);
    }
    public List<Trabajador> findAll(){
        return trabajadorRepository.findAll();
    }

    public void deleteById (Long id_trabajador){
        trabajadorRepository.deleteById(id_trabajador);
    }

    public Trabajador update(Trabajador trabajador){
        return trabajadorRepository.save(trabajador);
    }
}
