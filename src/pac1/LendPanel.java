package pac1;


import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

	public class LendPanel extends JPanel {
	    public LendPanel(MainFrame frame) {
	        //ボタンとかフィールド作成
	    	setLayout(new GridLayout(3,2));
	    	JTextField memberIdField=new JTextField();
	    	JTextField DVDCodeField=new JTextField();
	    	
	    	JButton reginsterBtn =new JButton("貸出");
	    	JButton backBtn= new JButton("戻る");
	    	
	    	//DB実行
	    	reginsterBtn.addActionListener(e->{  
	    		DB_Update.lendDVD(memberIdField.getText(),DVDCodeField.getText());
	            //JOptionPane.showMessageDialog(this, "貸し出しが完了しました");
	    		memberIdField.setText("");
	    		DVDCodeField.setText("");
	        });
	        //戻る
	    	backBtn.addActionListener(e->frame.showPanel("USER"));
	    	
	    	
	    	
	    	
	    	JLabel idLabel = new JLabel("会員ID");
	    	JLabel codeLabel = new JLabel("DVDコード");
	    	
       		// 会員ID　テキスト（フォント種類,フォントタイプ,文字サイズ）
	    	idLabel.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
       		// DVDコード　テキスト（フォント種類,フォントタイプ,文字サイズ）
	    	codeLabel.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
	    	
			//貸出ボタン　テキスト
	    	reginsterBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
	    		//文字色
	    	reginsterBtn.setForeground(Color.GRAY);
	    		//ボタン色
	    	reginsterBtn.setBackground(Color.CYAN);
	    	
	    		//戻るボタン　テキスト
	    	backBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
	    		//文字色
	    		backBtn.setForeground(Color.GRAY);
	    		//ボタン色
	    		backBtn.setBackground(Color.CYAN);
	    	
			//背景の色
			setBackground(Color.LIGHT_GRAY);
	    	
	    	
	    	
	        //部品追加
	    	add(idLabel);
	    	add(memberIdField);
	    	add(codeLabel);
	    	add(DVDCodeField);
	    	add(reginsterBtn);
	    	add(backBtn);
	    }
	

}
