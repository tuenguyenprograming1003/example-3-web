<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="vn.edu.webpr.model.Category" %>
<%@ page import="vn.edu.webpr.model.User" %>
<%
    Category c = (Category) request.getAttribute("category");
%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Category View</title></head>
<body>
<h2>Category Detail</h2>
<p>ID: <%= c != null ? c.getCateId() : "" %></p>
<p>Name: <%= c != null ? c.getCateName() : "" %></p>
<p>Owner: <%= c != null && c.getOwner() != null ? c.getOwner().getUserName() : "" %></p>
<p><a href="<%= request.getContextPath() %>/category">Back</a></p>
</body>
</html>

