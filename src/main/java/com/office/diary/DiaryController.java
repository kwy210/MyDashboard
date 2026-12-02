package com.office.diary;

import java.io.IOException;

import com.office.diary.DiaryDto;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("*.Diary")
public class DiaryController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	
	public DiaryController() {
		
	}
	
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
			throws ServletException, IOException{
		 HttpSession session = request.getSession(false);
		 String adminId = session == null ? null : (String) session.getAttribute("signinedAdminId");
	     if (adminId == null || adminId.isBlank()) {
	         response.sendRedirect(request.getContextPath() + "/signin_form.mem");
	         return;
		}
	     
	     String command = request.getRequestURI().substring(request.getContextPath().length());
	     DiaryService diaryService = new DiaryService(new DiaryDao());
	     
	     try {
	    	 if (!isPost) {
	    		switch (command) {
	    			case "/diary_form.Diary":
	    				request.setAttribute("diaryList", diaryService.formDiarys(adminId));
	    				request.getRequestDispatcher("/view/diary/form_Diary.jsp").forward(request, response);
	    				return;
	    			case "/write_form.Diary":
	    				request.getRequestDispatcher("/view/diary/form_Diary.jsp").forward(request, response);
	    				return;
	    			case "/edit_form.Diary":
                        DiaryDto diary =DiaryService.getDiary(parseDiaryNo(request), adminId);
                        if (diary == null) {
                        	response.sendError(HttpServletResponse.SC_NOT_FOUND);
                        	return;
                        }
                        request.setAttribute("diary", diary);
                        request.getRequestDispatcher("/view/diary/form_Diary.jsp").
                       
	    		}
	    		 
	    	 }
	     }
	
	        
	        
}

	private Object parseDiaryNo(HttpServletRequest request) {
		// TODO Auto-generated method stub
		return null;
	}
}
