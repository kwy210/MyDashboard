package com.office.memo;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("*.memo")
public class MemoController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        route(request, response, false);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        route(request, response, true);
    }

    private void route(HttpServletRequest request, HttpServletResponse response, boolean isPost)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        String adminId = session == null ? null : (String) session.getAttribute("signinedAdminId");
        if (adminId == null || adminId.isBlank()) {
            response.sendRedirect(request.getContextPath() + "/signin_form.mem");
            return;
        }

        String command = request.getRequestURI().substring(request.getContextPath().length());
        MemoService memoService = new MemoService(new MemoDao());

        try {
            if (!isPost) {
                switch (command) {
                    case "/list.memo":
                        request.setAttribute("memoList", memoService.listMemos(adminId));
                        request.getRequestDispatcher("/view/memo/memo_list.jsp").forward(request, response);
                        return;
                    case "/write_form.memo":
                        request.getRequestDispatcher("/view/memo/memo_form.jsp").forward(request, response);
                        return;
                    case "/edit_form.memo":
                        MemoDto memo = memoService.getMemo(parseMemoNo(request), adminId);
                        if (memo == null) {
                            response.sendError(HttpServletResponse.SC_NOT_FOUND);
                            return;
                        }
                        request.setAttribute("memo", memo);
                        request.getRequestDispatcher("/view/memo/memo_form.jsp").forward(request, response);
                        return;
                    default:
                        response.sendError(HttpServletResponse.SC_NOT_FOUND);
                        return;
                }
            }

            boolean success;
            String status;
            switch (command) {
                case "/write_confirm.memo":
                    success = memoService.saveMemo(request.getParameter("memo_title"),
                            request.getParameter("memo_content"), adminId);
                    status = "saved";
                    break;
                case "/modify_confirm.memo":
                    success = memoService.updateMemo(parseMemoNo(request),
                            request.getParameter("memo_title"), request.getParameter("memo_content"), adminId);
                    status = "updated";
                    break;
                case "/delete_confirm.memo":
                    success = memoService.deleteMemo(parseMemoNo(request), adminId);
                    status = "deleted";
                    break;
                default:
                    response.sendError(HttpServletResponse.SC_NOT_FOUND);
                    return;
            }

            if (!success) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "메모 정보를 확인해 주세요.");
                return;
            }
            response.sendRedirect(request.getContextPath() + "/list.memo?status=" + status);
        } catch (SQLException e) {
            throw new ServletException("메모를 처리하는 중 데이터베이스 오류가 발생했습니다.", e);
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "올바르지 않은 메모 번호입니다.");
        }
    }

    private int parseMemoNo(HttpServletRequest request) {
        return Integer.parseInt(request.getParameter("memo_no"));
    }
}
