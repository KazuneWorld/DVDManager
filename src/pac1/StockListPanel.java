package pac1;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.List;
import java.util.stream.Collectors;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class StockListPanel extends JPanel {
    private JTextArea area;
    private JTextField searchField;

    public StockListPanel(MainFrame frame) {
        setLayout(new BorderLayout());

        // 検索欄とボタンを上部に表示するパネル
        JPanel searchPanel = new JPanel(new FlowLayout());

        searchField = new JTextField(30); // 検索入力欄
        JButton searchButton = new JButton("検索実行");
        
        searchField.setBackground(Color.PINK);

        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        // 結果表示エリア
        area = new JTextArea();
        area.setEditable(false);
        
        area.setBackground(Color.BLUE);

        JScrollPane scrollPane = new JScrollPane(area);

        // 戻るボタン
        JButton backBtn = new JButton("戻る");
        backBtn.addActionListener(e -> frame.showPanel("USER"));
        
        
        
        
		//検索ボタン　テキスト
        searchButton.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 13));
		//文字色
        searchButton.setForeground(Color.GREEN);
		//ボタン色
        searchButton.setBackground(Color.RED);
		
        //TOP戻るボタン　テキスト
        backBtn.setFont(new Font("HGP創英角ﾎﾟｯﾌﾟ体", Font.PLAIN, 30));
		//文字色
		backBtn.setForeground(Color.ORANGE);
		//ボタン色
		backBtn.setBackground(Color.MAGENTA);
		
        
        

        // パネルに部品の追加
        add(searchPanel, BorderLayout.NORTH); // 上部に検索欄
        add(scrollPane, BorderLayout.CENTER); // 中央に結果表示
        add(backBtn, BorderLayout.SOUTH); // 下部に戻るボタン

        // 初期表示（全件）
        displayList(DB.getLentDVD());

        // 検索ボタンの処理
        searchButton.addActionListener(e -> {
            String keyword = searchField.getText().trim();
            List<String> DVDs = DB.getLentDVD();
            if (!keyword.isEmpty()) {
                DVDs = DVDs.stream()
                           .filter(dvd -> dvd.contains(keyword))
                           .collect(Collectors.toList());
            }
            displayList(DVDs);
        });
    }

    // 結果をテキストエリアに表示するメソッド
    private void displayList(List<String> list) {
        area.setText(""); // 一度クリア
        for (String dvd : list) {
            area.append(dvd + "\n");
        }
    }


	
    /*public StockListPanel(MainFrame frame) {
        //レイアウト追加
        setLayout(new BorderLayout());
        //複数行のテキストを入出力できるコンポーネント
        //JTextFeildは1行のみ
        JTextArea area = new JTextArea();
        area.setEditable(false);//編集不可
        //SELECTの結果をListで受け取る
        List<String> DVDs = DB.getLentDVD();
        //Listの先頭から末尾まで要素を取り出し
        for (String dvd : DVDs) {//Listから取り出した文字列bookを
        	//ドキュメントの末尾に追加
        	area.append(dvd + "\n");//\nは改行
        }
        //TOP戻るボタン
        JButton backBtn = new JButton("TOPへ戻る");
        backBtn.addActionListener(e -> frame.showPanel("TOP"));
        
        //パネルに部品の追加
        add(new JScrollPane(area), BorderLayout.CENTER);//中央
    	add(backBtn, BorderLayout.SOUTH);//下
    }*/
}

   