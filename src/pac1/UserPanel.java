package pac1;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JPanel;

public class UserPanel extends JPanel {
	public UserPanel(MainFrame frame) {	

		setLayout(new GridLayout(6, 1, 10, 10));
		//名前のテキストフィールド
		
		JButton lendBtn = new JButton("貸出処理");
		JButton returnBtn = new JButton("返却処理");
		JButton stocklistBtn = new JButton("在庫表示一覧");
		JButton backBtn = new JButton("戻る");
		
		//貸出パネルに画面遷移
		lendBtn.addActionListener(e -> frame.showPanel("LEND"));
		//返却パネルに画面遷移ボタン
		returnBtn.addActionListener(e -> frame.showPanel("RETURN"));
		//在庫一覧パネルに画面遷移
		stocklistBtn.addActionListener(e -> frame.showPanel("LIST"));
		//TOPに戻るボタン
		backBtn.addActionListener(e -> frame.showPanel("TOP"));

		
		
		
		
   		//貸出ボタン　テキスト
		lendBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
   		//文字色
		lendBtn.setForeground(Color.BLACK);
   		//ボタン色
		lendBtn.setBackground(Color.WHITE);
		
   		//返却ボタン　テキスト
		returnBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
   		//文字色
		returnBtn.setForeground(Color.BLACK);
   		//ボタン色
		returnBtn.setBackground(Color.WHITE);
		
   		//在庫一覧ボタン　テキスト
		stocklistBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
   		//文字色
		stocklistBtn.setForeground(Color.BLACK);
   		//ボタン色
   		stocklistBtn.setBackground(Color.WHITE);
		
   		//TOP戻るボタン　テキスト
		backBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
   		//文字色
   		backBtn.setForeground(Color.BLACK);
   		//ボタン色
   		backBtn.setBackground(Color.WHITE);
		
   		//背景の色
   		setBackground(Color.BLUE);
   		
   		
   		
		
		add(lendBtn);
		add(returnBtn);
		add(stocklistBtn);
		add(backBtn);
	}
}

	
