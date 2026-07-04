package pac1;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JPanel;

public class MemberPanel extends JPanel {
	
    public MemberPanel(MainFrame frame) {	
    	
	setLayout(new GridLayout(6, 1, 10, 10));
	//名前のテキストフィールド
	JButton registerBtn = new JButton("顧客登録");
	JButton updateBtn = new JButton("顧客名変更");
	JButton deleteBtn = new JButton("顧客削除");
	JButton backBtn = new JButton("戻る");
	JButton listButton =new JButton("顧客一覧");
	//登録パネルに画面遷移ボタン
	registerBtn.addActionListener(e -> frame.showPanel("ADDMEMBER"));
	//変更パネルに画面遷移ボタン
	updateBtn.addActionListener(e -> frame.showPanel("UPDATEMEMBER"));
	//削除パネルに画面遷移ボタン
	deleteBtn.addActionListener(e -> frame.showPanel("DELETEMEMBER"));
	//顧客一覧パネルに画面遷移ボタン
	listButton.addActionListener(e -> frame.showPanel("CLIST"));
    //TOPに戻るボタン
	backBtn.addActionListener(e -> frame.showPanel("STAFF"));


	listButton.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
	listButton.setForeground(Color.BLACK);
	listButton.setBackground(Color.WHITE);
	
	//はじめる　テキスト（フォント種類,フォントタイプ,文字サイズ）
	registerBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
	//文字色
	registerBtn.setForeground(Color.BLACK);
	//ボタン色
	registerBtn.setBackground(Color.WHITE);

	//はじめる　テキスト（フォント種類,フォントタイプ,文字サイズ）
	updateBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
	//文字色
	updateBtn.setForeground(Color.BLACK);
	//ボタン色
	updateBtn.setBackground(Color.WHITE);

	//はじめる　テキスト（フォント種類,フォントタイプ,文字サイズ）
	deleteBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
	//文字色
	deleteBtn.setForeground(Color.BLACK);
	//ボタン色
	deleteBtn.setBackground(Color.WHITE);

	//はじめる　テキスト（フォント種類,フォントタイプ,文字サイズ）
	backBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 20));
	//文字色
	backBtn.setForeground(Color.BLACK);
	//ボタン色
	backBtn.setBackground(Color.WHITE);


	setBackground(Color.RED);

	add(listButton);
	add(registerBtn);
	add(updateBtn);
	add(deleteBtn);
	add(backBtn);
}
}