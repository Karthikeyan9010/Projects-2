<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h2>Add Todo</h2>

<form action="/save" method="post">

Title:<input type="text" name="title"/><br>

Description:<input type="text" name="description"/><br>

Status:<input type="text" name="status"/><br>

<button type="submit">Save</button>


</form>

</body>
</html>