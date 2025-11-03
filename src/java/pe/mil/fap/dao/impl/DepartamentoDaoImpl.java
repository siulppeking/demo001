/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.mil.fap.dao.impl;

import java.util.ArrayList;
import java.util.List;
import pe.mil.fap.dao.DepartamentoDao;
import pe.mil.fap.db.ConexionDB;
import pe.mil.fap.models.Departamento;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author dukz
 */
public class DepartamentoDaoImpl implements DepartamentoDao {

    private final ConexionDB conexionDB;

    public DepartamentoDaoImpl() {
        conexionDB = new ConexionDB();
    }

    @Override
    public List<Departamento> listar() {
        List<Departamento> lista = new ArrayList<>();
        String sql = "select iddepartamento, nombre "
                + "from t_m_departamento "
                + "where estado = '1' "
                + "order by iddepartamento desc";
        try {
            Connection conn = conexionDB.getConnection();
            PreparedStatement ps = conn.prepareCall(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Departamento departamento = new Departamento();
                departamento.setIdDepartamento(rs.getInt(1));
                departamento.setNombre(rs.getString(2));

                lista.add(departamento);
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    @Override
    public Departamento buscarPorId(Integer idDepartamento) {
        Departamento departamento = new Departamento();
        String sql = "select iddepartamento, nombre "
                + "from t_m_departamento "
                + "where estado = '1' "
                + "and iddepartamento = ?";
        try {
            Connection conn = conexionDB.getConnection();
            PreparedStatement ps = conn.prepareCall(sql);
            ps.setInt(1, idDepartamento);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                departamento.setIdDepartamento(rs.getInt(1));
                departamento.setNombre(rs.getString(2));
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return departamento;
    }

}
