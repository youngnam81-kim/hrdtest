package book_mariadb_proj.book.connect;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {

//	db 접속 정보
	static String driver = "org.mariadb.jdbc.Driver";
	static String DB_HOST = "localhost";
	static String DB_PORT = "3306";
//	static String DB_NAME = "employees";
	static String DB_NAME = "hrdtest";
	
	static String DB_URL = "jdbc:mariadb://" + DB_HOST + ":" + DB_PORT + "/" + DB_NAME;

//	MariaDB 연결하기
	public static Connection getConnection() {

		Connection conn = null;
		try {
			conn = (Connection) DriverManager.getConnection(DB_URL, "root", "1234");
//			System.out.println("*** mariaDB 연결 성공 ***");
		} catch (SQLException e) {
			e.printStackTrace();
//			System.out.println("===========  DB 연결 실패 ================");
		}
		return conn;
	}

//	MariaDB 자원 반납
	public static void close(Statement stmt, Connection conn) {
		try {
			if (stmt != null)
				stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		try {
			if (conn != null)
				conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void close(PreparedStatement pstmt, Connection conn) {
		try {
			if (pstmt != null)
				pstmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		try {
			if (conn != null)
				conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void close(ResultSet rs, PreparedStatement pstmt, Connection conn) {
		try {
			if (rs != null)
				rs.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		try {
			if (pstmt != null)
				pstmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		try {
			if (conn != null)
				conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
