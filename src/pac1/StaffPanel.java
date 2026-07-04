package pac1;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JPanel;

public class StaffPanel extends JPanel {
public StaffPanel(MainFrame frame) {
	setLayout(new GridLayout(6, 1, 10, 10));
	
	JButton memberBtn = new JButton("顧客情報");
	JButton DVDButton =new JButton("DVD情報");
	JButton stocklistButton=new JButton("貸出中一覧");
	JButton backBtn = new JButton("戻る");
	JButton SQLButton=new JButton("SQL文実行");
	
	//登録パネルに画面遷移ボタン
	memberBtn.addActionListener(e -> frame.showPanel("MEMBER"));
	DVDButton.addActionListener(e -> frame. showPanel("DVD"));
	//在庫一覧パネルに画面遷移 
	stocklistButton.addActionListener(e -> frame.showPanel("LIST2"));
	//SQLパネルに画面遷移ボタン
    SQLButton.addActionListener(e -> frame.showPanel("SQL"));
	backBtn.addActionListener(e -> frame.showPanel("TOP"));
	

		memberBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
		//文字色
		memberBtn.setForeground(Color.BLACK);
		//ボタン色
		memberBtn.setBackground(Color.WHITE);
		
		DVDButton.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
		//文字色
		DVDButton.setForeground(Color.BLACK);
		//ボタン色
		DVDButton.setBackground(Color.WHITE);
		stocklistButton.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
		//文字色
		stocklistButton.setForeground(Color.BLACK);
		//ボタン色
		stocklistButton.setBackground(Color.WHITE);
	backBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
	//文字色
	backBtn.setForeground(Color.BLACK);
	//ボタン色
	backBtn.setBackground(Color.WHITE);
	
	SQLButton.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
	SQLButton.setForeground(Color.BLACK);
	SQLButton.setBackground(Color.WHITE);

	setBackground(Color.ORANGE);
	



	add(memberBtn);
	add(DVDButton);
	add(stocklistButton);
	add(SQLButton);
	add(backBtn);
	
}
	
	
}
