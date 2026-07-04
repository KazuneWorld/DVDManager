package pac1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DB_Insert {
	//DBアクセス＆ユーザー名とパスワード
	//定数フィールド
	private static final String URL = "jdbc:mysql://localhost:3306/rentalsystemdb";
	private static final String USER = "root";
	private static final String PASS = "root";
	
	//会員の登録メソッド   引数で受け取った氏名をmember表に追加
	public static void insertMember(String name) {
		try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
			PreparedStatement ps =
					conn.prepareStatement("INSERT INTO customer (name) VALUES (?)")) {
			
			ps.setString(1, name); //プレースホルダ(?)に値をセット
			ps.executeUpdate(); //SQL文の実行
			
		} catch (SQLException e) {
			e.printStackTrace(); //例外の内容と発生箇所を表示
		}
	}
	
	//DVDの登録
		public static void insertDVD(String title, String quantity) {
			
			try (Connection conn = DriverManager.getConnection(URL, USER, PASS);	
					PreparedStatement ps =
							conn.prepareStatement("INSERT INTO dvd (title, TotalStock, Stock) VALUES (?, ?, ?)")) {
					
					ps.setString(1, title); //プレースホルダ(?)に値をセット
					ps.setString(2, quantity); //プレースホルダ(?)に値をセット
					ps.setString(3, quantity); //プレースホルダ(?)に値をセット
					ps.executeUpdate(); //SQL文の実行
					
				} catch (SQLException e) {
					e.printStackTrace(); //例外の内容と発生箇所を表示
			}
			
			
			
		}
	
    
}
