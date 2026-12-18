<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="com.example.MySpringBoot.Employee" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Get Employee</title>
</head>
<body>
	<form action="get">
		Enter ID or Name: <input type="text" name="value"><br>&nbsp;<br>
		<input type="submit" value="Get Employee">
	</form>
	<br>
	<%
	Employee e = (Employee) request.getAttribute("emp");
	if (e != null) {
	%>
	ID: <%= e.getId() %><br>
	Name: <%= e.getName() %><br>
	Place: <%= e.getPlace() %><br>
	<%
	}
	%>
</body>
</html>