<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<%@ page language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<h2>Todo List</h2>

<a href="/new">Add Todo</a>

<table border="1">

<tr>
<th>ID</th>
<th>Title</th>
<th>Description</th>
<th>Status</th>
<th>Action</th>
</tr>

<c:forEach var="todo" items="${listTodos}">
<tr>
<td>${todo.id}</td>
<td>${todo.title}</td>
<td>${todo.description }</td>
<td>${todo.status}</td>

<td>
<a href="/edit/${todo.id}">Edit</a>
<a href="/delete/${todo.id}">Delete</a>
</td>
</tr>

</c:forEach>
</table>

</body>
</html>