package com.office.memo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.office.DatabaseInfo;

public class MemoDao implements DatabaseInfo {

    private Connection getConnection() throws SQLException {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC driver was not found", e);
        }
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    public List<MemoDto> selectAllMemos(String adminId) throws SQLException {
        String sql = "SELECT memoNo, memoTitle, memoContent, memoRegDate, memoModDate "
                   + "FROM tbl_memo WHERE admin_id = ? ORDER BY memoNo DESC";
        List<MemoDto> memos = new ArrayList<>();

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, adminId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    memos.add(mapMemo(rs));
                }
            }
        }
        return memos;
    }

    public MemoDto selectMemo(int memoNo, String adminId) throws SQLException {
        String sql = "SELECT memoNo, memoTitle, memoContent, memoRegDate, memoModDate "
                   + "FROM tbl_memo WHERE memoNo = ? AND admin_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, memoNo);
            pstmt.setString(2, adminId);
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next() ? mapMemo(rs) : null;
            }
        }
    }

    public int insertMemo(MemoDto memo, String adminId) throws SQLException {
        String sql = "INSERT INTO tbl_memo (admin_id, memoTitle, memoContent) VALUES (?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, adminId);
            pstmt.setString(2, memo.getMemo_title());
            pstmt.setString(3, memo.getMemo_content());
            return pstmt.executeUpdate();
        }
    }

    public int updateMemo(MemoDto memo, int memoNo, String adminId) throws SQLException {
        String sql = "UPDATE tbl_memo SET memoTitle = ?, memoContent = ? "
                   + "WHERE memoNo = ? AND admin_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, memo.getMemo_title());
            pstmt.setString(2, memo.getMemo_content());
            pstmt.setInt(3, memoNo);
            pstmt.setString(4, adminId);
            return pstmt.executeUpdate();
        }
    }

    public int deleteMemo(int memoNo, String adminId) throws SQLException {
        String sql = "DELETE FROM tbl_memo WHERE memoNo = ? AND admin_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, memoNo);
            pstmt.setString(2, adminId);
            return pstmt.executeUpdate();
        }
    }

    private MemoDto mapMemo(ResultSet rs) throws SQLException {
        return new MemoDto(
            rs.getInt("memoNo"),
            rs.getString("memoTitle"),
            rs.getString("memoContent"),
            rs.getString("memoRegDate"),
            rs.getString("memoModDate")
        );
    }
}
