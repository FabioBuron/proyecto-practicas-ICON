package com.iconmm.apirestful.controller;

import com.iconmm.apirestful.entity.Baja;
import com.iconmm.apirestful.entity.Notificacion;
import com.iconmm.apirestful.entity.Trabajador;
import com.iconmm.apirestful.service.TrabajadorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/trabajador")
//http://localhost:8080/trabajadores
public class TrabajadorController {
    private TrabajadorService trabajadorService;

    public TrabajadorController(TrabajadorService trabajadorService) {
        this.trabajadorService = trabajadorService;
    }

    @PostMapping ("/trabajador")
    public Trabajador create (@RequestBody Trabajador trabajador){
        return trabajadorService.create(trabajador);
    }
    @GetMapping ("/trabajadores")
    public List<Trabajador> findAll(){
        return trabajadorService.findAll();
    }
    //GET
    //http://localhost:8080/trabajadores/53
    @GetMapping("/trabajador/{id_trabajador}")
    public Trabajador findById (@PathVariable Long id_trabajador){
        return trabajadorService.findById(id_trabajador);
    }

    @PutMapping
    public Trabajador update (@RequestBody  Trabajador trabajador){
        Trabajador trabajadorDB = trabajadorService.findById(trabajador.getId_trabajador());
        trabajadorDB.setNombre(trabajador.getNombre());
        trabajadorDB.setApellido1(trabajador.getApellido1());
        trabajadorDB.setApellido2(trabajador.getApellido2());
        trabajadorDB.setCargo(trabajador.getCargo());
        return trabajadorService.update(trabajadorDB);
    }

    @DeleteMapping("/{id_trabajador}")
    public void deleteById (@PathVariable Long id_trabajador){
        trabajadorService.deleteById(id_trabajador);
    }
}
