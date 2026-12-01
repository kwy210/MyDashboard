package com.office.memo;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class MemoService {

	private final MemoDao memoDao;

	public MemoService(MemoDao memoDao) {
		this.memoDao = memoDao;
	}

	public int listConfirm(HttpServletRequest request, HttpServletResponse response) {
		List<MemoDto> memoList = memoDao.selectAllMemos();
		request.setAttribute("memoList", memoList);
		return 1;
	}
}
