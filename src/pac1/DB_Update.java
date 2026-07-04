package pac1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JOptionPane;

public class DB_Update {
	//DBアクセス＆ユーザー名とパスワード
	//定数フィールド
	private static final String URL = "jdbc:mysql://localhost:3306/rentalsystemdb";
	private static final String USER = "root";
	private static final String PASS = "root";
	
	//DVDの貸出処理 
		public static boolean lendDVD(String memberId, String DVDCode) {
		    try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {

		        // 在庫確認のみ
		        int stock = 0;
		        try (PreparedStatement stockStmt = conn.prepareStatement(
		                 "SELECT stock FROM dvd WHERE code = ?")) {
		            stockStmt.setString(1, DVDCode);
		            ResultSet rs = stockStmt.executeQuery();
		            if (rs.next()) {
		                stock = rs.getInt("stock");
		            }
		        }

		        if (stock <= 0) {
		            JOptionPane.showMessageDialog(null, "在庫がありません。貸出できません。");
		            return false;
		        }

		        // 在庫あり → 貸出処理 & 在庫更新
		        try (
		            PreparedStatement insertStmt = conn.prepareStatement(
		                "INSERT INTO lend (id, code) VALUES (?, ?)");
		            PreparedStatement updateStmt = conn.prepareStatement(
		                "UPDATE dvd SET stock = stock - 1 WHERE code = ?")
		        ) {
		            insertStmt.setString(1, memberId);
		            insertStmt.setString(2, DVDCode);
		            insertStmt.executeUpdate();

		            updateStmt.setString(1, DVDCode);
		            updateStmt.executeUpdate();

		            JOptionPane.showMessageDialog(null, "貸出完了しました！");
		            return true;
		        }

		    } catch (SQLException e) {
		        e.printStackTrace();
		        return false;
		    }
		}
	
	/*public static void LendSituation(String id, String code) {
	try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
	        String lend_flgid = id;
			PreparedStatement ps =
					conn.prepareStatement("UPDATE dvd SET lend_flgid = ? WHERE id = ?, code = ?")) {
			
			ps.setString(1, lend_flgid); //1つ目のプレースホルダ(?)に値をセット
			ps.executeUpdate(); //SQL文の実行
			
		} catch (SQLException e) {
			e.printStackTrace(); //例外の内容と発生箇所を表示
		}
}*/
	
		//DVDの返却処理
		public static void returnDVD(String memberId, String DVDCode) {
		    try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {

		        // 件数取得
		        int count = 0;
		        try (PreparedStatement countStmt = conn.prepareStatement(
		                 "SELECT COUNT(*) FROM lend WHERE id = ? AND code = ?")) {
		            countStmt.setString(1, memberId);
		            countStmt.setString(2, DVDCode);
		            ResultSet rs = countStmt.executeQuery();
		            if (rs.next()) {
		                count = rs.getInt(1);
		            }
		        }

		        if (count > 0) {
		            // lendテーブルから削除
		            try (PreparedStatement deleteStmt = conn.prepareStatement(
		                     "DELETE FROM lend WHERE id = ? AND code = ?")) {
		                deleteStmt.setString(1, memberId);
		                deleteStmt.setString(2, DVDCode);
		                deleteStmt.executeUpdate();
		            }

		            // dvdテーブルの在庫を増加
		            try (PreparedStatement updateStmt = conn.prepareStatement(
		                     "UPDATE dvd SET stock = stock + ? WHERE code = ?")) {
		                updateStmt.setInt(1, count); // 増加する数量
		                updateStmt.setString(2, DVDCode);
		                updateStmt.executeUpdate();
		            }

		            // メッセージ表示
		            JOptionPane.showMessageDialog(null, "返却処理が完了しました！");
		        } else {
		            JOptionPane.showMessageDialog(null, "返却対象の貸出履歴が見つかりません。");
		        }

		    } catch (SQLException e) {
		        e.printStackTrace();
		    }
		}
	
	//顧客情報変更（1つ目の引数に顧客ID、2つ目の引数に変更後の名前を渡して！！！！！！！）
	public static void UpdateCustomer(String memberId, String afterName) {
		try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
				PreparedStatement ps =
						conn.prepareStatement("UPDATE customer SET name = ? WHERE id = ?")) {
				
				ps.setString(1, afterName); //1つ目のプレースホルダ(?)に値をセット
				ps.setString(2, memberId); //2つ目のプレースホルダ(?)に値をセット
				ps.executeUpdate(); //SQL文の実行
				
			} catch (SQLException e) {
				e.printStackTrace(); //例外の内容と発生箇所を表示
			}
	}
	
	//DVD情報変更（1つ目の引数にDVDコード、2つ目の引数に変更後のタイトルを渡して！！！！！！！）
	public static void UpdateDVD(String code, String afterTitle) {
		try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
				PreparedStatement ps =
						conn.prepareStatement("UPDATE dvd SET title = ? WHERE code = ?")) {
				
				ps.setString(1, afterTitle); //1つ目のプレースホルダ(?)に値をセット
				ps.setString(2, code); //2つ目のプレースホルダ(?)に値をセット
				ps.executeUpdate(); //SQL文の実行
				
			} catch (SQLException e) {
				e.printStackTrace(); //例外の内容と発生箇所を表示
			}
	}
	
	
    /*public static void ReturnLendSituation(String id, String code) {
		try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
				PreparedStatement ps =
						conn.prepareStatement("UPDATE dvd SET lend_flg = ? WHERE code = ?")) {
				
				ps.setString(1, id); //1つ目のプレースホルダ(?)に値をセット
				ps.setString(2, code); //2つ目のプレースホルダ(?)に値をセット
				ps.executeUpdate(); //SQL文の実行
				
			} catch (SQLException e) {
				e.printStackTrace(); //例外の内容と発生箇所を表示
			}
	}
	public static void ReturnLendSituation(String text) {
		// TODO 自動生成されたメソッド・スタブ
		
	}*/
	
}
