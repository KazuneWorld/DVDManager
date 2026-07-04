package pac1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

	public class DB {
		//DBアクセス＆ユーザー名とパスワード
		//定数フィールド
		private static final String URL = "jdbc:mysql://localhost:3306/rentalsystemdb";
		private static final String USER = "root";
		private static final String PASS = "root";
	
		//貸出可否リスト1
		public static List<String> getLentDVD() {
			//戻り値となるList生成
			List<String> DVDs = new ArrayList<>();
			
			try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
					Statement st = conn.createStatement();
					
					ResultSet rs =
							st.executeQuery("SELECT code, title, stock FROM dvd")) {

				String lendStatus;
				int stock;
				//ResultSetのデータを1行づつdvdリストに追加
				while (rs.next()) {
						
						stock = Integer.parseInt(rs.getString("stock"));
						if(stock != 0) {
							lendStatus = "貸出可能";
						}else{
							lendStatus = "貸出不可";
						}
						 DVDs.add(rs.getString("code")+"-"+rs.getString("title")+"："+lendStatus);	 
				}
				
				} catch (SQLException e) {
					e.printStackTrace(); //例外の内容と発生箇所を表示
				}
			
				return DVDs;
		}
		
		//貸出可否リスト2
		public static List<String> getLentDVD2() {
			//戻り値となるList生成
			List<String> DVDs = new ArrayList<>();
			
			try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
					Statement st = conn.createStatement();
					
					ResultSet rs =
							st.executeQuery("select dvd.code, dvd.title, dvd.stock, lend.id from dvd left join lend on dvd.code = lend.code order by dvd.code, lend.id;")) {
		
				String  memberID;
				//ResultSetのデータを1行づつdvdリストに追加
				while (rs.next()) {
					memberID =rs.getString("lend.id");
					if(memberID != null) {
						 DVDs.add(rs.getString("dvd.code")+"-"+rs.getString("dvd.title")+"  |会員ID :"+rs.getString("lend.id"));	
					}	 
				}
				
				} catch (SQLException e) {
					e.printStackTrace(); //例外の内容と発生箇所を表示
				}
			
				return DVDs;
		}
		
		//sql実行用
		public static void SQL(String sql) {
				 try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
				       Statement stmt = conn.createStatement()) {
				        stmt.executeUpdate(sql); // SQL文を直接実行
				        JOptionPane.showMessageDialog(null, "実行しました。");
				        

				    } catch (SQLException e) {
				        e.printStackTrace();
				        JOptionPane.showMessageDialog(null, "SQL文が間違っています。");
				    }
		}
		
		//顧客一覧表示
		public static List<String> customerList() {
			//戻り値となるList生成
			List<String> Customers = new ArrayList<>();
			
			try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
					Statement st = conn.createStatement();
					
					ResultSet rs =
							st.executeQuery("SELECT id, name FROM customer")) {

				//ResultSetのデータを1行づつcustomersリストに追加
				while (rs.next()) {
					Customers.add(rs.getString("id")+"-"+rs.getString("name"));	 
				}
				
				} catch (SQLException e) {
					e.printStackTrace(); //例外の内容と発生箇所を表示
				}
			
				return Customers;
		}
		//DVD一覧表示
		public static List<String> DVDList() {
			//戻り値となるList生成
			List<String> DVDs = new ArrayList<>();
			
			try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
					Statement st = conn.createStatement();
					
					ResultSet rs =
							st.executeQuery("SELECT code, title, TotalStock, Stock FROM dvd")) {

				//ResultSetのデータを1行づつcustomersリストに追加
				while (rs.next()) {
					DVDs.add(rs.getString("code")+"-"+rs.getString("title")+"　総在庫："+rs.getString("TotalStock")+"　店内在庫："+rs.getString("Stock"));	 
				}
				
				} catch (SQLException e) {
					e.printStackTrace(); //例外の内容と発生箇所を表示
				}
			
				return DVDs;
		}
		
		

}



