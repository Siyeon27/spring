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
<strong>세션의 값</strong><br/>
<img src="/common/images/img_2.jpg" />

<div>
	<c:out value="${sesName }" />님
	<c:out value="${sesAge }" />살
	<br/>
	<a href="/useHttpSessionGet">Controller에서 값 얻기</a>
	<a href="/useHttpSessionRemove">Controller에서 값 삭제</a>
</div>
</body>
</html>