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

<div>
	<h2>requestScope</h2>
	<c:out value="${requestScope.sesName }" />님
	<c:out value="${requestScope.sesAge }" />살
	<br/>
	
	<h2>sessionScope</h2>
	<c:out value="${sessionScope.sesName }" />님
	<c:out value="${sessionScope.sesAge }" />살
	<br/>
	
	<a href="/useSessionAttributesGet">Controller에서 Model 값 얻기</a>
	<a href="/useSessionAttributesRemove">Controller에서 Model 값 삭제(HttpSession)</a>
	<a href="/useSessionAttributesRemove2">Controller에서 Model 값 삭제(SessionStatus)</a>
</div>
</body>
</html>