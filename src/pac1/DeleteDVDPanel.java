package pac1;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class DeleteDVDPanel extends JPanel {
	
    public DeleteDVDPanel(MainFrame frame) {	
    	
	setLayout(new GridLayout(2,2));
	JTextField codeField = new JTextField();
	//名前のテキストフィールド
	JButton deleteBtn = new JButton("削除");
	JButton backBtn = new JButton("戻る");
	//削除ボタン
	deleteBtn.addActionListener(e ->{
	DB_Delete.DeleteDVD(codeField.getText());
	//JOptionPane.showMessageDialog(this,"削除しました。");
	codeField.setText("");
    });
    
    //MEMBERに戻るボタン
	backBtn.addActionListener(e -> frame.showPanel("DVD"));

    JLabel titleLabel = new JLabel("DVDコード");
 	
 	titleLabel.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
	
 	deleteBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
	//文字色
	deleteBtn.setForeground(Color.BLACK);
	//ボタン色
	deleteBtn.setBackground(Color.WHITE);
	backBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
	//文字色
	backBtn.setForeground(Color.BLACK);
	//ボタン色
	backBtn.setBackground(Color.WHITE);
	setBackground(Color.LIGHT_GRAY);

 	
 	
	
	add(titleLabel);
    add(codeField);
    add(deleteBtn);
    add(backBtn);
  }
}
