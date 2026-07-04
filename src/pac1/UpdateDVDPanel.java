package pac1;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class UpdateDVDPanel extends JPanel {

    public UpdateDVDPanel(MainFrame frame) {	
    	
        //ボタンとかフィールド作成
    	setLayout(new GridLayout(3,2));
    	JTextField codeField=new JTextField();
    	JTextField titleField=new JTextField();
    	
    	JButton updateBtn =new JButton("変更");
    	JButton backBtn= new JButton("戻る");
    	
    	//DB実行
    	updateBtn.addActionListener(e->{   		
    		DB_Update.UpdateDVD(codeField.getText(),titleField.getText());
            JOptionPane.showMessageDialog(this, "タイトルを変更しました");
            codeField.setText("");
            titleField.setText("");
        });
        //TOP戻る
    	backBtn.addActionListener(e->frame.showPanel("DVD"));
        
    	JLabel idLabel = new JLabel("DVDコード");
    	JLabel codeLabel = new JLabel("新しく付けるタイトルを入力");
    	
   		// 会員ID　テキスト（フォント種類,フォントタイプ,文字サイズ）
    	idLabel.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
   		// DVDコード　テキスト（フォント種類,フォントタイプ,文字サイズ）
    	codeLabel.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
    	
        //部品追加
    	updateBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
		//文字色
    	updateBtn.setForeground(Color.YELLOW);
		//ボタン色
    	updateBtn.setBackground(Color.RED);
    	
    	backBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
		//文字色
    	backBtn.setForeground(Color.BLUE);
		//ボタン色
    	backBtn.setBackground(Color.GRAY);
    	
    	add(idLabel);
    	add(codeField);
    	add(codeLabel);
    	add(titleField);
    	add(updateBtn);
    	add(backBtn);
}
}
