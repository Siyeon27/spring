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
	
});//ready

</script>
</head>
<body>
<div id="referrer">
<strong>include 연습</strong><br/>

<strong>&lt; c:import &gt;</strong>
<div>
	<c:import url="/data/useRequest" /><!-- Mapping명 -->
	<c:import url="/WEB-INF/views/common/common.jsp" /><!-- JSP를 직접 include -->
</div>
<strong>&lt; jsp:import &gt;</strong>
<div>
	<%-- <jsp:include page="/data/useRequest" /> --%>
	<jsp:include page="/WEB-INF/views/common/common.jsp" />
</div>

<div>
	<div>
		<%@ include file="/WEB-INF/views/common/common2.jsp" %>
		<%= msg %>
	</div>
</div>
</div>
</body>
</html>