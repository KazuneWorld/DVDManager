package pac1;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class AddDVDPanel extends JPanel {
	
    public AddDVDPanel(MainFrame frame) {	
        
		 //レイアウトに新しいGridLayout(2, 2)
		setLayout(new GridLayout(3, 2));
        
      //ボタンやフィールド作成
        JTextField titleField = new JTextField();
        JTextField quantityField =new JTextField();
        JButton registerBtn = new JButton("登録");
        JButton backBtn = new JButton("戻る");
        
      //登録ボタンが押されたらIDとタイトル
        registerBtn.addActionListener(e -> {
            DB_Insert.insertDVD(titleField.getText(),quantityField.getText());
            JOptionPane.showMessageDialog(this, "登録しました。");
            titleField.setText("");
            quantityField.setText("");
        });
      //パネルに部品追加
        backBtn.addActionListener(e -> frame.showPanel("DVD"));
        
        JLabel titleLabel = new JLabel("タイトル");
        JLabel quantityLabel = new JLabel("枚数");
    	
    	titleLabel.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
    	quantityLabel.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
      //パネルに部品追加
        registerBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
   		//文字色
   		registerBtn.setForeground(Color.BLACK);
   		//ボタン色
   		registerBtn.setBackground(Color.WHITE);
   		backBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
		//文字色
		backBtn.setForeground(Color.BLACK);
		//ボタン色
		backBtn.setBackground(Color.WHITE);
		setBackground(Color.LIGHT_GRAY);
		
        add(titleLabel);
        add(titleField);
        add(quantityLabel);
        add(quantityField);
        add(registerBtn);
        add(backBtn);
    }
}