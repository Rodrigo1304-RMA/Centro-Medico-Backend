/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package CentroMedico.MicroAtencion;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author PC- Usuario
 */
public interface Repositorio extends JpaRepository<AtencionMedica, Long> {
    
}
