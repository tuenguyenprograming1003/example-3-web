<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="vn.edu.webpr.model.Category" %>
<%@ page import="vn.edu.webpr.model.User" %>
<%
    User u = (User) session.getAttribute("account");
    List<Category> categories = (List<Category>) request.getAttribute("categories");
%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>User Home</title></head>
<body>
<h2>User Home - Welcome <%= u != null ? u.getFullName() : "" %></h2>
<a href="<%= request.getContextPath() %>/category?action=new">Thêm category</a>
<table border="1">
<tr><th>ID</th><th>Name</th><th>Owner</th><th>Actions</th></tr>
<% if (categories != null) for (Category c : categories) { %>
<tr>
<td><%= c.getCateId() %></td>
<td><%= c.getCateName() %></td>
<td><%= c.getOwner() != null ? c.getOwner().getUserName() : "" %></td>
<td>
<a href="<%= request.getContextPath() %>/category?action=view&id=<%= c.getCateId() %>">View</a>
<% if (u != null && c.getOwner() != null && c.getOwner().getId() == u.getId()) { %>
 | <a href="<%= request.getContextPath() %>/category?action=edit&id=<%= c.getCateId() %>">Edit</a>
 | <a href="<%= request.getContextPath() %>/category?action=delete&id=<%= c.getCateId() %>" onclick="return confirm('Delete?')">Delete</a>
<% } %>
</td>
</tr>
<% } %>
</table>
</body>
</html>

