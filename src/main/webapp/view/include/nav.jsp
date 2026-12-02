<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>


    
    <nav>
    
    <div class="nav_wrap">
    <a href="<%= request.getContextPath() %>/">홈</a>
    &nbsp;&nbsp;
    
   <c:choose>
   
   		<c:when test="${empty sessionScope.signinedAdminId}">
   			&nbsp;&nbsp; | &nbsp;&nbsp;
   			<a href="${pageContext.request.contextPath}/signup_form.mem">회원 가입</a>
   			&nbsp;&nbsp; | &nbsp;&nbsp;
   			<a href="${pageContext.request.contextPath}/signin_form.mem">로그인</a>
   		</c:when>
   
   		<c:otherwise>
   			&nbsp;&nbsp; | &nbsp;&nbsp;
			<a href="${pageContext.request.contextPath}/signout_confirm.mem">로그아웃</a>
			&nbsp;&nbsp; | &nbsp;&nbsp;
			<a href = "${pageContext.request.contextPath}/list.memo">메모</a>
			&nbsp;&nbsp; | &nbsp;&nbsp;
			<a href = "${pageContext.request.contextPath}/todo.todo">TODO</a>
		</c:otherwise>
   
   
   </c:choose>
    
   
    
    
    </div>
    
    </nav>