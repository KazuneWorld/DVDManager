package pac1;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class UpdateMemberPanel extends JPanel {
	
    public UpdateMemberPanel(MainFrame frame) {	
    	
        //ボタンとかフィールド作成
    	setLayout(new GridLayout(3,2));
    	JTextField memberIdField=new JTextField();
    	JTextField memberNameField=new JTextField();
    	
    	JButton updateBtn =new JButton("変更");
    	JButton backBtn= new JButton("戻る");
    	
    	//DB実行
    	updateBtn.addActionListener(e->{   		
    		DB_Update.UpdateCustomer(memberIdField.getText(),memberNameField.getText());
            JOptionPane.showMessageDialog(this, "顧客名を変更しました");
            memberIdField.setText("");
            memberNameField.setText("");
        });
        //TOP戻る
    	backBtn.addActionListener(e->frame.showPanel("MEMBER"));
    	JLabel memberLabel = new JLabel("会員ID");
   	    JLabel newnameLabel = new JLabel("新しく付ける名前を入力");
     	
     	memberLabel.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
 
   	    newnameLabel.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
   	
   	    updateBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
  		//文字色
  		updateBtn.setForeground(Color.BLACK);
  		//ボタン色
  		updateBtn.setBackground(Color.WHITE);
   	
  		backBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
		//文字色
		backBtn.setForeground(Color.BLACK);
		//ボタン色
		backBtn.setBackground(Color.WHITE);
		setBackground(Color.LIGHT_GRAY);
  		
   	
        //部品追加
   	    add(memberLabel);
   	    add(memberIdField);
   	    add(newnameLabel);
   	    add(memberNameField);
   	    add(updateBtn);
      	add(backBtn);
}
}
