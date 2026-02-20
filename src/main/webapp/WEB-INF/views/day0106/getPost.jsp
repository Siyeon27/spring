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
<strong><c:out value="${ requestScope.method }" /></strong> 방식의 요청 처리 <br/>
<img src="/common/images/img_3.jpg" />
</body>
</html>