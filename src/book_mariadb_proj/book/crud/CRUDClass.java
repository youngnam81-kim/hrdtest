package book_mariadb_proj.book.crud;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import book_mariadb_proj.book.connect.DBConnection;

public class CRUDClass {

	public CRUDClass() {

//		createTable();
//		dropTable();
//		insertUsers("1", "홍길동");
//		insertUsers("2", "일지매");
//		insertUsers("3", "세종대왕");
//		insertUsers("4", "장영실");
//		deleteUsers("4");
//		updateUsers("2", "일지매_수정후");
//		selectUsers();
		selectTest();

	}

	private void updateUsers(String id, String name) {
		System.out.println("--------- 레코드 내용 수정 START -----------");
		String sql = "update users set name = ? where id = ?";
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DBConnection.getConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, name);
			pstmt.setString(2, id);
			int rows = pstmt.executeUpdate();
			System.out.println("----- " + rows + "행이 수정됨");
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBConnection.close(pstmt, conn);
		}
		System.out.println("--------- 레코드 내용 수정 END -----------");
	}

	private void deleteUsers(String id) {
		System.out.println("--------- 레코드 삭제 START -----------");
		String sql = "delete from users where id = ?";
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DBConnection.getConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, id);
			int rows = pstmt.executeUpdate();
			System.out.println("----- " + rows + "행이 삭제됨.");
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBConnection.close(pstmt, conn);
		}
		System.out.println("--------- 레코드 삭제 END -----------");
	}

	private void insertUsers(String id, String name) {
		System.out.println("--------- 레코드 추가 START -----------");
		String sql = "insert into users(id, name) values (?, ?)";
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DBConnection.getConnection();
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, id);
			pstmt.setString(2, name);
			int rows = pstmt.executeUpdate();
			System.out.println("-----" + rows + "행이 추가되었음");
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBConnection.close(pstmt, conn);
		}
		System.out.println("--------- 레코드 추가 END -----------");
	}

	private void selectUsers() {
		System.out.println("--------- 레코드 내용 확인 START -----------");
		String sql = "select * from users";
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			conn = DBConnection.getConnection();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();

			if (!rs.next()) {
				System.out.println("users 테이블에 조회된 결과 없음");
			} else {
				int rowCount = 0;
				do {
					rowCount++;
					String id = rs.getString("id");
					String name = rs.getString("name");
					System.out.println("ID: " + id + "   NAME: " + name);
				} while (rs.next());
				System.out.println("~~ 테이블에 " + rowCount + "행이 있음 ");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBConnection.close(rs, pstmt, conn);
		}
		System.out.println("--------- 레코드 내용 확인 END -----------");
	}

	private void createTable() {
		System.out.println("--------- 새로운 테이블 생성 START -----------");
		String sql = "create table if not exists users(\r\n" + "	id varchar(50),\r\n" + "	name varchar(100)\r\n"
				+ ")";
		Connection conn = null;
		Statement stmt = null;

		try {
			conn = DBConnection.getConnection();
			stmt = conn.createStatement();
			stmt.execute(sql);
			System.out.println("users 테이블이 존재합니다.");
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBConnection.close(stmt, conn);
		}
		System.out.println("--------- 새로운 테이블 생성 END -----------");
	}

	private void dropTable() {
		System.out.println("--------- 테이블 삭제 START -----------");
		String sql = "drop table users";
		Connection conn = null;
		Statement stmt = null;
		try {
			conn = DBConnection.getConnection();
			stmt = conn.createStatement();
			stmt.execute(sql);
			System.out.println("users 테이블이 삭제됨");
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBConnection.close(stmt, conn);
		}
		System.out.println("--------- 테이블 삭제 END -----------");
	}
	
	
	private void selectTest() {
		System.out.println("----------- Test 내용 확인 START ------------");
		
		String test[] = {
				"1) 2022년 이후 출판된 도서를 검색하시오",
				"2) 홍길동 회원이 대출한 도서 목록을 출럭하시오",
				"3) 반납하지 않은 도서 목록을 출력하시오",
				"4)도서별 대출횟수를 출력하시오",
				"5) 대출 횟수가 2 번 이상인 책을 출력하시오",
				"6)가격이 가장 비싼 도서를 출력하시오"
			};
		
		String sql[] = {
				"SELECT * FROM BOOK WHERE PUB_YEAR >= 2022",
				"SELECT *\n"
				+ "		FROM RENTAL R\n"
				+ "		JOIN BOOK_MEMBER B ON R.MEMBER_ID = B.MEMBER_ID AND B.NAME='홍길동'\n"
				+ "		JOIN BOOK BOOK ON R.BOOK_ID = BOOK.BOOK_ID",
				"SELECT * \n"
				+ "		FROM BOOK B\n"
				+ "		JOIN RENTAL R ON B.BOOK_ID=R.BOOK_ID\n"
				+ "		WHERE RETURN_DATE IS NULL",
				"SELECT COUNT(R.BOOK_ID) RENTAL_CNT, B.TITLE\n"
				+ "		FROM RENTAL R\n"
				+ "		JOIN BOOK B ON R.BOOK_ID=B.BOOK_ID\n"
				+ "		GROUP BY R.BOOK_ID\n"
				+ "		ORDER BY RENTAL_CNT DESC",
				"SELECT COUNT(R.BOOK_ID) RENTAL_CNT, B.TITLE\n"
				+ "		FROM RENTAL R\n"
				+ "		JOIN BOOK B ON R.BOOK_ID=B.BOOK_ID\n"
				+ "		GROUP BY R.BOOK_ID\n"
				+ "		HAVING COUNT(R.BOOK_ID)>2\n"
				+ "		ORDER BY RENTAL_CNT DESC",
				"SELECT * FROM BOOK\n"
				+ "		WHERE PRICE = (SELECT MAX(PRICE) FROM BOOK)"
		};

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			for ( int i = 0 ; i < sql.length ; i++) {
				conn = DBConnection.getConnection();
				pstmt = conn.prepareStatement(sql[i]);
				rs = pstmt.executeQuery();

				System.out.println();
				System.out.println(test[i]);
				if (!rs.next()) {
					System.out.println("테이블에 조회된 결과 없음");
				} else {
					do {
						if(i==3||i==4) {
							System.out.println("("+rs.getString("rental_cnt")+")회\t" + rs.getString("title"));
						}else if(i==5) {
							System.out.println("("+rs.getString("price")+") "+rs.getString("title"));
						}else {
							System.out.println("("+rs.getString("pub_year")+") "+rs.getString("title"));
						}
					
					} while (rs.next());
					System.out.println();
					System.out.println("==========================================");
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBConnection.close(rs, pstmt, conn);
		}
			
		System.out.println("------------ Test 내용 확인 END ------------");
	}
}
