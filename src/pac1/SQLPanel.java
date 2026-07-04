
package pac1;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class SQLPanel extends JPanel {
	
    public SQLPanel(MainFrame frame) {	
    	
	setLayout(new GridLayout(2,2));
	JTextField SQLField = new JTextField();
	//テキストフィールド
	JButton executeBtn = new JButton("実行");
	JButton backBtn = new JButton("戻る");
	//実行ボタン
	executeBtn.addActionListener(e ->{

	DB.SQL(SQLField.getText());
	SQLField.setText("");
    });
    
    //戻るボタン
	backBtn.addActionListener(e -> frame.showPanel("STAFF"));
	add(new JLabel("実行するSQL文"));
    add(SQLField);
    add(executeBtn);
    add(backBtn);
}

}
