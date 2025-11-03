/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package pe.mil.fap.controllers;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import pe.mil.fap.dao.DepartamentoDao;
import pe.mil.fap.dao.impl.DepartamentoDaoImpl;
import pe.mil.fap.models.Departamento;

/**
 *
 * @author dukz
 */
public class HomeController extends HttpServlet {

    private final DepartamentoDao departamentoDao;

    public HomeController() {
        this.departamentoDao = new DepartamentoDaoImpl();
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");

        if (accion == null || accion.equals("listar")) {
            listar(request, response);
        } else if (accion.equals("detalle")) {
            detalle(request, response);
        }
    }

    protected void listar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Departamento> listaDepartamento = departamentoDao.listar();
        request.setAttribute("tomcat", System.getProperty("user.dir"));
        request.setAttribute("departamentos", listaDepartamento);
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    protected void detalle(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer idDepartamento = Integer.valueOf(request.getParameter("idDepartamento"));
        Departamento departamento = departamentoDao.buscarPorId(idDepartamento);
        request.setAttribute("departamento", departamento);
        request.getRequestDispatcher("/WEB-INF/views/departamento-detalle.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

}
