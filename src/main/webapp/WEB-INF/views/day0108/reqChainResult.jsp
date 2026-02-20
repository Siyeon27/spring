<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<!-- jQuery CDN 시작 -->
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>

<script type="text/javascript">
$(function(){
	$("#referrer").html("<strong>" + document.referrer + "</strong>")
});//ready

</script>
</head>
<body>
<div id="referrer">

</div>
<strong>연결응답</strong><br/>
<img src="/common/images/img_2.jpg" />

<div>
	<c:out value="${requestScope.name }" />님
	<c:out value="${requestScope.age }" />살
</div>
</body>
</html>