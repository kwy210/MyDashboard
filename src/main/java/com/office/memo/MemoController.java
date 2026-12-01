package com.office.memo;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("*.mem")
public class MemoController extends HttpServlet  {
	private static final long serialVersionUID = 1L;
	
	public MemoController() {
	    super();
	}
	
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String requestURI = request.getRequestURI();
		String contextPath = request.getContextPath();
		String command = requestURI.substring(contextPath.length());
		
		MemoService memoService = null;
		String nextPage = null;

		switch (command) {
		case "/list.mem":
		    memoService = new MemoService();            // memoService로 메모 목록 가져오기
		    
		    
		    List<Memo> memoList = memoService.getMemoList();   // 서비스에게 목록을 달라고 요청
		    
		    
		    request.setAttribute("memoList", memoList);  // JSP가 쓸 수 있게 request에 담기
		    
		     
		    nextPage = "/memoList.jsp";
		    break;
	}
	


}
