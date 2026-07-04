
package pac1;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class AddMemberPanel extends JPanel {
	
    public AddMemberPanel(MainFrame frame) {	
    	
	setLayout(new GridLayout(2,2));
	JTextField nameField = new JTextField();
	//名前のテキストフィールド
	JButton registerBtn = new JButton("登録");
	JButton backBtn = new JButton("戻る");
	//登録ボタン
	registerBtn.addActionListener(e ->{
    //TOPに戻るボタン
	DB_Insert.insertMember(nameField.getText());
	JOptionPane.showMessageDialog(this,"名前の登録が完了しました。");
	nameField.setText("");
    });
    
    //MEMBERに戻るボタン
	backBtn.addActionListener(e -> frame.showPanel("MEMBER"));

JLabel titleLabel = new JLabel("氏名");
 	
 	titleLabel.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
    //MEMBERに戻るボタン
	backBtn.addActionListener(e -> frame.showPanel("MEMBER"));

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
    add(nameField);
    add(registerBtn);
    add(backBtn);
}

}
