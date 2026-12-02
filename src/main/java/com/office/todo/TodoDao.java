package com.office.todo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import com.office.DatabaseInfo;

public class TodoDao implements DatabaseInfo{

	public int  insertNewRegiste(TodoDao todoDao) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = -1;
		
		Class.forName(DRIVER);
		
		conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
		
		String sql = "insert into "
				+ "tbl_todo( "
				+ 		"todoTitle, "
				+ 		"todoContent) "
				+ 	"values(?, ?)  ";
				
		pstmt = conn.prepareStatement(sql);

		pstmt.setString(1, );
		
		try {
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			
		}
		
		
	}
	
}
