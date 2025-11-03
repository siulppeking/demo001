<%-- 
    Document   : home
    Created on : 2 nov 2025, 16:19:19
    Author     : dukz
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h4>Ubicacion Tomcat: ${tomcat}</h4>

        <table border="1">
            <thead>
                <tr>
                    <th>N°</th>
                    <th>Nombre</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="i" items="${departamentos}" varStatus="loop">
                    <tr>
                        <td> ${loop.index + 1}</td>
                        <td>${i.nombre}</td>
                        <td>
                            <a href="<c:url value="/home?accion=detalle&idDepartamento=${i.idDepartamento}"/>">Detalle</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>

    </body>
</html>
