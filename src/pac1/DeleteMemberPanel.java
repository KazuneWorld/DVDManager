package pac1;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class DeleteMemberPanel extends JPanel {
	
    public DeleteMemberPanel(MainFrame frame) {	
    	
	setLayout(new GridLayout(2,2));
	JTextField idField = new JTextField();
	//名前のテキストフィールド
	JButton deleteBtn = new JButton("削除");
	JButton backBtn = new JButton("戻る");
	//削除ボタン
	deleteBtn.addActionListener(e ->{
	DB_Delete.DeleteMember(idField.getText());
	//JOptionPane.showMessageDialog(this,"退会が完了しました。");
	idField.setText("");
    });
    
    //MEMBERに戻るボタン
	backBtn.addActionListener(e -> frame.showPanel("MEMBER"));

	JLabel titleLabel = new JLabel("顧客ID");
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
   add(idField);
   add(deleteBtn);
   add(backBtn);
  }
}

