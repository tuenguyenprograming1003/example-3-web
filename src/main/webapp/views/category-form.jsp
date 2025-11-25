<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="vn.edu.webpr.model.Category" %>
<%
    Category c = (Category) request.getAttribute("category");
    boolean edit = c != null && c.getCateId() != 0;
%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Category Form</title></head>
<body>
<h2><%= edit ? "Edit" : "New" %> Category</h2>
<form method="post" action="<%= request.getContextPath() %>/category">
    <% if (edit) { %>
        <input type="hidden" name="cateId" value="<%= c.getCateId() %>" />
    <% } %>
    Name: <input type="text" name="cateName" value="<%= edit ? c.getCateName() : "" %>"/><br/>
    Icons: <input type="text" name="icons" value="<%= edit ? c.getIcons() : "" %>"/><br/>
    <button type="submit">Save</button>
</form>
</body>
</html>

