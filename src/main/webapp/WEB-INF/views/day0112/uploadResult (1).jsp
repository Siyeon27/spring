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
	$("#referer").html("<strong>"+ document.referrer +"</strong>");
	
	$("#btn").click(function(){
		$("#frm").submit();
	});//click
});//class
</script>
</head>
<body>
<div id="referer"></div>
<strong>업로드 결과</strong><br>
<div>
업로더 명 : <c:out value="${ param.uploder }"/>
<a href="/day0109/imgView?img=${fDTO.upFileName }">파일보기</a>

<a href="javascript:history.back()">뒤로</a>
</div>
</body>
</html>