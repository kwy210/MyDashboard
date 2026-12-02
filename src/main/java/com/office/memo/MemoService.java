package com.office.memo;

import java.sql.SQLException;
import java.util.List;

public class MemoService {

    private final MemoDao memoDao;

    public MemoService(MemoDao memoDao) {
        this.memoDao = memoDao;
    }

    public List<MemoDto> listMemos(String adminId) throws SQLException {
        return memoDao.selectAllMemos(adminId);
    }

    public MemoDto getMemo(int memoNo, String adminId) throws SQLException {
        return memoDao.selectMemo(memoNo, adminId);
    }

    public boolean saveMemo(String title, String content, String adminId) throws SQLException {
        if (title == null || title.isBlank() || title.trim().length() > 200
                || content == null || content.isBlank() || content.length() > 10000) {
            return false;
        }
        return memoDao.insertMemo(new MemoDto(title.trim(), content), adminId) > 0;
    }

    public boolean updateMemo(int memoNo, String title, String content, String adminId)
            throws SQLException {
        if (memoNo <= 0 || title == null || title.isBlank() || title.trim().length() > 200
                || content == null || content.isBlank() || content.length() > 10000) {
            return false;
        }
        return memoDao.updateMemo(new MemoDto(title.trim(), content), memoNo, adminId) > 0;
    }

    public boolean deleteMemo(int memoNo, String adminId) throws SQLException {
        return memoNo > 0 && memoDao.deleteMemo(memoNo, adminId) > 0;
    }
}
