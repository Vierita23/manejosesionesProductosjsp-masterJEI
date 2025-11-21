<%--
  Created by IntelliJ IDEA.
  User: Personal
  Date: 20/11/2025
  Time: 19:08
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" import="java.util.*, models.Producto, java.util.Optional" %>
<%
    List<Producto> productos = (List<Producto>) request.getAttribute("productos");
    Optional<String> username = (Optional<String>) request.getAttribute("username");
%>
<html>
<head>
    <title>Listado Productos</title>
</head>
<body>
<h1>Listado de productos</h1>
<% if (username != null && username.isPresent()) { %>
<div>Hola <%=username.get()%>, Bienvenido!</div>
<p><a href="<%=request.getContextPath()%>/producto/form">Crear un producto</a></p>
<% } %>
<table>
    <tr>
        <th>ID Poducto</th>
        <th>Nombre del Producto</th>
        <th>Categoría</th>
        <th>Stock</th>
        <th>Descripción</th>
        <th>Fecha Elaboración</th>
        <th>Fecha Caducidad</th>
        <th>Condición</th>
        <% if (username != null && username.isPresent()) { %>
        <th>Precio</th>
        <th>Acción</th>
        <% } %>
    </tr>
    <% if (productos != null) { %>
    <% for (Producto p : productos) {%>
    <tr>
        <td><%=p.getId()%></td>
        <td><%=p.getNombreProducto()%></td>
        <td><%=p.getCategoria().getNombre()%></td>
        <td><%=p.getStock()%></td>
        <td><%=p.getDescripcion()%></td>
        <td><%=p.getCodigo()%></td>
        <td><%=p.getFechaElaboracion()%></td>
        <td><%=p.getFechaCaducidad()%></td>
        <td><%=p.getCondicion()%></td>
        <% if (username != null && username.isPresent()) { %>
        <td><%=p.getPrecio()%></td>
        <td>
            <a href="<%=request.getContextPath()%>/agregar-carro?id=<%=p.getId()%>">Agregar al carro</a>
        </td>
        <% } %>
    </tr>
    <% } %>
    <% } %>
</table>
</body>
</html>
