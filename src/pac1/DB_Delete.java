package pac1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JOptionPane;

public class DB_Delete {
	//DBアクセス＆ユーザー名とパスワード
	//定数フィールド
	private static final String URL = "jdbc:mysql://localhost:3306/rentalsystemdb";
	private static final String USER = "root";
	private static final String PASS = "root";
	
	//会員削除メソッド
    public static void DeleteMember(String id) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {

            // lendテーブルに該当IDがあるかチェック
            String checkSql = "SELECT COUNT(*) FROM lend WHERE id = ?";
            try (PreparedStatement checkPs = conn.prepareStatement(checkSql)) {
                checkPs.setString(1, id);
                ResultSet rs = checkPs.executeQuery();

                if (rs.next()) {
                    int count = rs.getInt(1);
                    if (count > 0) {
                        JOptionPane.showMessageDialog(null,
                            "この会員はDVD貸出中のため削除できません。");
                        return;
                    }
                }
            }
            // 削除処理
            String deleteSql = "DELETE FROM customer WHERE id = ?";
            try (PreparedStatement deletePs = conn.prepareStatement(deleteSql)) {
                deletePs.setString(1, id);
                int rowsAffected = deletePs.executeUpdate();

                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(null,
                        "会員の削除が成功しました。");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace(); 
        }
    }
	
    
    
    // DVD削除メソッド
    public static void DeleteDVD(String code) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {

            // totalstockとstockの一致確認
            String checkSql = "SELECT totalstock, stock FROM dvd WHERE code = ?";
            try (PreparedStatement checkPs = conn.prepareStatement(checkSql)) {
                checkPs.setString(1, code);
                ResultSet rs = checkPs.executeQuery();

                if (rs.next()) {
                    int totalstock = rs.getInt("totalstock");
                    int stock = rs.getInt("stock");

                    if (totalstock != stock) {
                        // 一致しない場合のみメッセージ表示
                        JOptionPane.showMessageDialog(null,
                            "貸出中のDVDがあるため削除できません。");
                        return;
                    }
                } else {
                    
                    return;
                }
            }
            // 削除処理
            String deleteSql = "DELETE FROM dvd WHERE code = ?";
            try (PreparedStatement deletePs = conn.prepareStatement(deleteSql)) {
                deletePs.setString(1, code);
                int rowsAffected = deletePs.executeUpdate();

                if (rowsAffected > 0) {
                    // 削除成功メッセージ表示
                    JOptionPane.showMessageDialog(null,
                        "削除しました。");
                }
                
            }

        } catch (SQLException e) {
            e.printStackTrace(); 
        }
	}

	
}


