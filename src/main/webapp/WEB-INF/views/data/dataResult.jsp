<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<!-- bootstrap CDN 시작 -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
<!-- bootstrap CDN 끝 -->

<!-- jQuery CDN 시작 -->
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>

<script type="text/javascript">
$(function(){
	
});//ready

</script>
</head>
<body>
<h2><c:out value="${data.name }님 (${data.age }살)" /> 안녕하세요?</h2> <br/>
<h2><c:out value="${requestScope.data.name }님 (${requestScope.data.age }살)" /> 안녕하세요?</h2> <br/>
<h2><c:out value="${ip }" />, <c:out value="${ua }" /></h2> <br/>

<c:if test="${empty data.hobby }">
	취미가 없습니다.
</c:if>

<c:forEach var="hobby" items="${data.hobby }">
	<c:out value="${hobby }" /> <br/>
</c:forEach>

<ul>
	<c:forEach var="pDTO" items="${requestScope.psData }" varStatus="i">
		<li>
			<c:out value="${i.count }. ${pDTO.name }님 ${pDTO.age }세" />
			
			<c:if test="${empty pDTO.hobby }">
				취미가 없습니다.
			</c:if>
				
			<c:forEach var="hobby" items="${pDTO.hobby }">
				<c:out value="${hobby }" /> 
			</c:forEach>
		
		</li>
	</c:forEach>
</ul>

<div>
	<a href="javascript:history.back()">뒤로</a>
</div>

</body>
</html>