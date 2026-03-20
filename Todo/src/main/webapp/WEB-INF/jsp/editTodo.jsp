<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>

<%@ page contentType="text/html; charset=UTF-8" %>

<html>
<head>
<meta charset="UTF-8">
<title>Edit Todo</title>
</head>
<body>

<h2>Edit Todo</h2>

<form action="/updateTodo" method="post">

<input type="hidden" name="id" value="${todo.id }"/>

<label>Title:</label>
<input type="text" name="title" value="${todo.title }"/>

<br><br>

<label>Description:</label>
<input type="text" name="description" value="${todo.description }"/>

<br><br>

<label>Status</label>
<input type="text" name="status" value="${todo.status }">

<br><br>

<button type="submit">Update Todo</button>
</form>

</body>
</html>