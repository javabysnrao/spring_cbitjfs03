<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page isELIgnored="false"%>    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
  <fieldset>
     <legend>User Data</legend>
     <table align="center">
        <tr><td>Name</td><td>${u.name}</td></tr>
         <tr><td>Email</td><td>${u.email}</td></tr>
          <tr><td>Contact</td><td>${u.contact}</td></tr>
           <tr><td>Address</td><td>${u.address}</td></tr>
     </table>
     <a href="index.jsp">Home</a>
  </fieldset>
</body>
</html>