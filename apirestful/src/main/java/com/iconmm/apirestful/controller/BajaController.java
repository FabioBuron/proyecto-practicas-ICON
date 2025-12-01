package com.iconmm.apirestful.controller;

import com.iconmm.apirestful.entity.Baja;

import com.iconmm.apirestful.service.BajaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("")
public class BajaController {

    private BajaService bajaService;

    public BajaController(BajaService bajaService) {
        this.bajaService = bajaService;
    }
    @CrossOrigin("http://127.0.0.1:3000")
    @PostMapping("/baja")
    public Baja create (@RequestBody Baja baja){
        return bajaService.create(baja);
    }
    @CrossOrigin(origins = "http://127.0.0.1:3000")
    @GetMapping("/bajas")
    public List<Baja> findAll () {return bajaService.findAll();}

    @CrossOrigin(origins = "http://127.0.0.1:3000")
    @GetMapping("/baja/{id_baja}")
    public Baja findById (@PathVariable Long id_baja){
        return bajaService.findById(id_baja);
    }

    @CrossOrigin(origins = "http://127.0.0.1:3000")
    @PutMapping("/baja")
    public Baja update (@RequestBody  Baja baja){

        return bajaService.update(baja);
    }

    @CrossOrigin(origins = "http://127.0.0.1:3000")
    @DeleteMapping("/{id_baja}")
    public void deleteById (@PathVariable Long id_baja){
        bajaService.deleteById(id_baja);
    }

}
