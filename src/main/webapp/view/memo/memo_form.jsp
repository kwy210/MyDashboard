<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="isEdit" value="${not empty memo}" />
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <jsp:include page="../include/title.jsp" />
    <link href="<%= request.getContextPath() %>/res/css/memo/memo.css?v=3"
          rel="stylesheet" type="text/css">
</head>
<body>
    <jsp:include page="../include/header.jsp" />
    <jsp:include page="../include/nav.jsp" />

    <main class="memo-section">
        <div class="memo-wrap">
            <header class="memo-heading">
                <div>
                    <p class="memo-eyebrow">MY DASHBOARD</p>
                    <h1>${isEdit ? '메모 수정' : '새 메모'}</h1>
                    <p class="memo-intro">제목과 내용을 입력해 메모를 저장하세요.</p>
                </div>
            </header>

            <form class="memo-editor" action="${pageContext.request.contextPath}/${isEdit ? 'modify_confirm' : 'write_confirm'}.memo" method="post">
                <c:if test="${isEdit}">
                    <input type="hidden" name="memo_no" value="<c:out value='${memo.memo_no}' />">
                </c:if>

                <label for="memo-title">제목</label>
                <input id="memo-title" type="text" name="memo_title" maxlength="200"
                       placeholder="메모 제목을 입력하세요" value="<c:out value='${memo.memo_title}' />" required>

                <label for="memo-content">내용</label>
                <textarea id="memo-content" name="memo_content" rows="12" maxlength="10000"
                          placeholder="기억하고 싶은 내용을 적어 보세요" required><c:out value="${memo.memo_content}" /></textarea>

                <div class="memo-form-actions">
                    <a class="memo-secondary-button" href="${pageContext.request.contextPath}/list.memo">취소</a>
                    <button class="memo-primary-button" type="submit">${isEdit ? '수정 저장' : '메모 저장'}</button>
                </div>
            </form>
        </div>
    </main>

    <jsp:include page="../include/footer.jsp" />
</body>
</html>
