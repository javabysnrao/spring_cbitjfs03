<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>	
<%@page isELIgnored="false" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC"
	crossorigin="anonymous">
</head>
<body>
	<div class="border" style="margin-top: 100px">
		<table class="table table-striped" align="center">
			<tbody>
                <tr><td>Id</td><td>Name</td><td>Age</td><td>Role</td><td>Matches</td><td>Score</td><td>Address</td><td>Action</td></tr>
			    <c:forEach var="c" items="${cp}">
			      <tr><td>${c.id}</td><td>${c.name}</td><td>${c.age}</td><td>${c.role}</td><td>${c.matches}</td><td>${c.score}</td><td>${c.address}</td><td><a class="btn btn-danger" href="deleteplayer?id=${c.id}">Delete</a></td></tr>
			    </c:forEach>
			</tbody>
		</table>
		<table align="center">
		  <tr><td><a href="index.jsp">Home</a></td></tr>
		</table>
	</div>
</body>
</html>