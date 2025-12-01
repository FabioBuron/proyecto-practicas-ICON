package com.iconmm.apirestful.repository;


import com.iconmm.apirestful.entity.Trabajador;
import org.springframework.data.jpa.repository.JpaRepository;




public interface TrabajadorRepository extends JpaRepository<Trabajador, Long> {
    Trabajador findByNombreAndApellido1AndApellido2(String nombre, String apellido1, String apellido2);
}
