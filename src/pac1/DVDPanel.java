package pac1;


	
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JPanel;
 
	
public class DVDPanel extends JPanel {
	   
		public DVDPanel(MainFrame frame) {
			setLayout(new GridLayout(6, 1, 10, 10));
			//名前のテキストフィールド
			JButton registerBtn = new JButton("DVD登録");
			JButton updateBtn = new JButton("DVDタイトル変更");
			JButton deleteBtn = new JButton("DVD削除");
			JButton backBtn = new JButton("戻る");
			JButton listBtn = new JButton("DVD一覧");
			//登録パネルに画面遷移ボタン
			registerBtn.addActionListener(e -> frame.showPanel("ADDDVD"));
			//変更パネルに画面遷移ボタン
			updateBtn.addActionListener(e -> frame.showPanel("UPDATEDVD"));
			//削除パネルに画面遷移ボタン
			deleteBtn.addActionListener(e -> frame.showPanel("DELETEDVD"));
			//DVDリストパネルに画面遷移ボタン
			listBtn.addActionListener(e -> frame.showPanel("DLIST"));
		    //TOPに戻るボタン
			backBtn.addActionListener(e -> frame.showPanel("STAFF"));


			listBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
			listBtn.setForeground(Color.GREEN);
			listBtn.setBackground(Color.RED);
			
			
			//ADDDVDのボタン
			registerBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
    		//文字色
			registerBtn.setForeground(Color.GREEN);
    		//ボタン色
			registerBtn.setBackground(Color.RED);
			
			//UPDATEDVDボタン
			updateBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
    		//文字色
			updateBtn.setForeground(Color.BLACK);
    		//ボタン色
			updateBtn.setBackground(Color.RED);
			
			//DELETEDVDのボタン
			deleteBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
    		//文字色
			deleteBtn.setForeground(Color.GREEN);
    		//ボタン色
			deleteBtn.setBackground(Color.ORANGE);
			
			//STAFFのボタン
			backBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
    		//文字色
			backBtn.setForeground(Color.PINK);
    		//ボタン色
			backBtn.setBackground(Color.MAGENTA);
            
			//背景の色
	   		setBackground(Color.DARK_GRAY);
			
	   		
	   		add(listBtn);
		    add(registerBtn);
		    add(updateBtn);
		    add(deleteBtn);
		    add(backBtn);
	}

}

