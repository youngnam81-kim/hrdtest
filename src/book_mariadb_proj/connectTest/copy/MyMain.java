package book_mariadb_proj.connectTest.copy;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MyMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// DB 연결 정보
		String driver = "org.mariadb.jdbc.Driver";
		String DB_HOST = "localhost";
		String DB_PORT = "3306";
		String DB_NAME = "employees";
		String DB_URL = "jdbc:mariadb://" + DB_HOST + ":" + DB_PORT + "/" + DB_NAME;

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			// 드라이버 로드
			Class.forName(driver);

			// DB 연결 (사용자명과 비밀번호를 적절히 변경하세요)
			conn = (Connection) DriverManager.getConnection(DB_URL, "root", "1234");

			if (conn != null) {
				System.out.println("DB 접속 성공");
			}

			// 쿼리 실행
			String sql = "SELECT * FROM dept_emp where emp_no='10003' ";
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();

			// 결과 처리
			while (rs.next()) {
				String userId = rs.getString(1);
				String password = rs.getString(2);
				String name = rs.getString(3);

				System.out.println("사용자ID: " + userId);
				System.out.println("비밀번호: " + password);
				System.out.println("이름: " + name);
				System.out.println("------------------------");
			}

		} catch (ClassNotFoundException e) {
			System.out.println("드라이버 로드 실패");
			e.printStackTrace();
		} catch (SQLException e) {
			System.out.println("DB 접속 실패");
			e.printStackTrace();
		} finally {
			// 자원 해제
			try {
				if (rs != null)
					rs.close();
				if (pstmt != null)
					pstmt.close();
				if (conn != null)
					conn.close();
				System.out.println("자원 해제 완료");
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

}
