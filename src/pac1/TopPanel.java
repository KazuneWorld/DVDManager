package pac1;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class TopPanel extends JPanel {
	private JButton userButton;
	private JButton staffButton;
	private JButton exitButton; // 終了ボタン追加
	
    public TopPanel(MainFrame frame) {
       setLayout(new GridLayout(6, 1, 10, 10));
       //GridLayout(行数、列数、水平方向、垂直方向)
       

       userButton=new JButton("はじめる");
       staffButton =new JButton("管理画面");
       exitButton = new JButton("終了");
       
       // 「はじめる」ボタンの設定
       userButton.addActionListener(e -> frame.showPanel("USER"));
       // 「管理画面」ボタンの設定
       staffButton.addActionListener(e -> frame. showPanel("STAFF"));
       // 「終了」ボタンの設定
       exitButton.addActionListener(e -> System.exit(0));
       
       		JLabel label = new JLabel("DVDレンタルシステム");
       		label.setHorizontalAlignment(SwingConstants.CENTER);
       		label.setVerticalAlignment(SwingConstants.CENTER);
       		
       	    // DVDレンタルシステム　テキスト（フォント種類,フォントタイプ,文字サイズ）
       		label.setFont(new Font("UD デジタル 教科書体 NK-B", Font.ITALIC, 120));
       		label.setForeground(Color.GREEN);
       		
       		//はじめる　テキスト（フォント種類,フォントタイプ,文字サイズ）
       		userButton.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 30));
       		//文字色
       		userButton.setForeground(Color.BLUE);
       		//ボタン色
       		userButton.setBackground(Color.CYAN);
       		
       		//管理画面　テキスト
       		staffButton.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 30));
       		//文字色
       		staffButton.setForeground(Color.ORANGE);
       		//ボタン色
       		staffButton.setBackground(Color.YELLOW);
       		
       		//終了　テキスト
       		exitButton.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 30));
       		//文字色
       		exitButton.setForeground(Color.PINK);
       		//ボタン色
       		exitButton.setBackground(Color.MAGENTA);
       		
       		
       		
       		//背景の色
       		setBackground(Color.PINK);
       		
       		

       		
       add(new JLabel(""));
       add(label);
       add(userButton);
       add(staffButton);
       add(exitButton);         // 終了ボタン
    
    }
}
