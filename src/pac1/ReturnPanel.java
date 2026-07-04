package pac1;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class ReturnPanel extends JPanel {
    public ReturnPanel(MainFrame frame) {
        //ボタンとか作
    	setLayout(new GridLayout(3,2));
    	JTextField memberIdField=new JTextField();
    	JTextField DVDcodeField=new JTextField();
    	
    	JButton returnBtn =new JButton("返却");
    	JButton backBtn= new JButton("戻る");
    	
    	//DB返却処理
    	returnBtn.addActionListener(e->{   		
    		DB_Update.returnDVD(memberIdField.getText(),DVDcodeField.getText());
    		//JOptionPane.showMessageDialog(this, "返却しました。");
    		memberIdField.setText("");
    		DVDcodeField.setText("");
    	});
    	
    	//TOPに戻るボタン
    	backBtn.addActionListener(e->frame.showPanel("USER"));
    	
    	
    	
    	
    	JLabel idLabel = new JLabel("会員ID");
    	JLabel codeLabel = new JLabel("DVDコード");
    	
   		// 会員ID　テキスト（フォント種類,フォントタイプ,文字サイズ）
    	idLabel.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
   		// DVDコード　テキスト（フォント種類,フォントタイプ,文字サイズ）
    	codeLabel.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
    	
		//返却ボタン　テキスト
    	returnBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
    		//文字色
    	returnBtn.setForeground(Color.BLACK);
    		//ボタン色
    	returnBtn.setBackground(Color.WHITE);
    	
    		//戻るボタン　テキスト
    	backBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
    		//文字色
    		backBtn.setForeground(Color.BLACK);
    		//ボタン色
    		backBtn.setBackground(Color.WHITE);
    	
		//背景の色
		setBackground(Color.LIGHT_GRAY);
    	
    	
    	//パネルに部品の追加
    	add(idLabel);
    	add(memberIdField);
    	add(codeLabel);
    	add(DVDcodeField);
    	add(returnBtn);
    	add(backBtn);
    }
}


