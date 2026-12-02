<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.office.memo.MemoDto" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    List<MemoDto> memoList = (List<MemoDto>) request.getAttribute("memoList");
%>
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
                    <h1>내 메모</h1>
                    <p class="memo-intro">기록하고 싶은 생각을 편하게 남겨 보세요.</p>
                </div>
                <a class="memo-primary-button" href="<%= request.getContextPath() %>/write_form.memo">+ 새 메모</a>
            </header>

            <% String status = request.getParameter("status"); %>
            <% if ("saved".equals(status) || "updated".equals(status) || "deleted".equals(status)) { %>
                <p class="memo-notice" role="status">
                    <%= "saved".equals(status) ? "메모를 저장했어요." : "updated".equals(status) ? "메모를 수정했어요." : "메모를 삭제했어요." %>
                </p>
            <% } %>

            <section class="memo-list" aria-label="메모 목록">
                <% if (memoList == null || memoList.isEmpty()) { %>
                    <div class="memo-empty">
                        <h2>아직 메모가 없습니다</h2>
                        <p>새 메모를 작성하면 이곳에 표시됩니다.</p>
                    </div>
                <% } else { %>
                    <% for (MemoDto memo : memoList) { %>
                        <article class="memo-card">
                            <div class="memo-card-heading">
                                <h2><c:out value="<%= memo.getMemo_title() %>" /></h2>
                                <span class="memo-number">#<%= memo.getMemo_no() %></span>
                            </div>
                            <p class="memo-content"><c:out value="<%= memo.getMemo_content() %>" /></p>
                            <div class="memo-meta">
                                <span>작성 <time><c:out value="<%= memo.getMemo_reg_date() %>" /></time></span>
                                <% if (memo.getMemo_mod_date() != null
                                        && !memo.getMemo_mod_date().equals(memo.getMemo_reg_date())) { %>
                                    <span>수정 <time><c:out value="<%= memo.getMemo_mod_date() %>" /></time></span>
                                <% } %>
                                <div class="memo-actions">
                                    <a class="memo-secondary-button" href="<%= request.getContextPath() %>/edit_form.memo?memo_no=<%= memo.getMemo_no() %>">수정</a>
                                    <form action="<%= request.getContextPath() %>/delete_confirm.memo" method="post"
                                          onsubmit="return confirm('이 메모를 삭제할까요?');">
                                        <input type="hidden" name="memo_no" value="<%= memo.getMemo_no() %>">
                                        <button class="memo-delete-button" type="submit">삭제</button>
                                    </form>
                                </div>
                            </div>
                        </article>
                    <% } %>
                <% } %>
            </section>
        </div>
    </main>

    <jsp:include page="../include/footer.jsp" />
</body>
</html>
