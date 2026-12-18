<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.List,com.example.MySpringBoot.Employee" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Get Employee</title>
</head>
<body>
	<form action="getemp">
		Search By:
		<select name="type">
			<option value="all">All Employees</option>
			<option value="id">ID</option>
			<option value="name">Name (Exact)</option>
			<option value="like">Name (Contains)</option>
			<option value="gt">ID Greater Than</option>
			<option value="lt">ID Less Than</option>
			<option value="between">ID Between</option>
		</select>
		&nbsp;
		Value: <input type="text" name="value">
		&nbsp;
		End (for Between): <input type="text" name="end">
		&nbsp;
		<input type="submit" value="Search">
	</form>
	<br>
	<%
	List<Employee> list = (List<Employee>) request.getAttribute("emps");
	if (list != null) {
		if (list.isEmpty()) {
	%>
		No employees found.
	<%
		} else {
			for (Employee e : list) {
	%>
		ID: <%= e.getId() %><br>
		Name: <%= e.getName() %><br>
		Place: <%= e.getPlace() %><br><br>
	<%
			}
		}
	}
	%>
</body>
</html>