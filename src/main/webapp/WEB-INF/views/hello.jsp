<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	안녕 Spring MVC<br>
	
	내 이름은 <strong><c:out value="${name }" /></strong><br/>
	오늘은 <c:out value="${date }" />
</body>
</html>