/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package pe.mil.fap.dao;

import java.util.List;
import pe.mil.fap.models.Departamento;

/**
 *
 * @author dukz
 */
public interface DepartamentoDao {

    public List<Departamento> listar();
    
    public Departamento buscarPorId(Integer idDepartamento);

}
