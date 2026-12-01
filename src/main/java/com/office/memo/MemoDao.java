package com.office.memo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import java.util.Vector;

import com.office.DatabaseInfo;

public class MemoDao implements DatabaseInfo {

    public List<MemoDto> selectAllMemos() {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List<MemoDto> memoDtos = new Vector<>();

        try {
            Class.forName(DRIVER);
            conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

            String sql = "SELECT memoNo, memoTitle, memoContent, memoRegDate, memoModDate "
                       + "FROM tbl_memo ORDER BY memoNo DESC";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                MemoDto memoDto = new MemoDto(
                    rs.getInt("memoNo"),
                    rs.getString("memoTitle"),
                    rs.getString("memoContent"),
                    rs.getString("memoRegDate"),
                    rs.getString("memoModDate")
                );
                memoDtos.add(memoDto);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return memoDtos;
    }
}
