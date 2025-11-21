<%--
  Created by IntelliJ IDEA.
  User: Personal
  Date: 20/11/2025
  Time: 18:47
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="models.ItemCarro" %>
<%@ page import="java.util.List" %>

<%
    List<ItemCarro> carro = (List<ItemCarro>) session.getAttribute("carro");
    double total = 0;
%>

<html>
<head>
    <title>Carro de Compras</title>
</head>
<body>
<h1>Carro de Compras</h1>

<% if (carro == null || carro.isEmpty()) { %>
<p>No hay productos en el carro.</p>
<% } else { %>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Nombre</th>
        <th>Precio</th>
        <th>Cantidad</th>
        <th>Subtotal</th>
    </tr>

    <%
        for (ItemCarro item : carro) {
            total += item.getSubtotal();
    %>
    <tr>
        <td><%= item.getProducto().getId() %></td>
        <td><%= item.getProducto().getNombreProducto() %></td>
        <td><%= item.getProducto().getPrecio() %></td>
        <td><%= item.getCantidad() %></td>
        <td><%= item.getSubtotal() %></td>
    </tr>
    <% } %>

    <tr>
        <td colspan="4" align="right"><strong>Total:</strong></td>
        <td><%= total %></td>
    </tr>
</table>

<% } %>

<p><a href="<%=request.getContextPath()%>/productos">Seguir comprando</a></p>
<p><a href="<%=request.getContextPath()%>/index.html">Volver</a></p>

</body>
</html>
