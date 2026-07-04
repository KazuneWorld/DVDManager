package pac1;

import java.awt.BorderLayout;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
//貸出中書籍一覧表示画面
public class DVDListPanel extends JPanel {
    public DVDListPanel(MainFrame frame) {
        //レイアウト追加
        setLayout(new BorderLayout());
        //複数行のテキストを入出力できるコンポーネント
        //JTextFeildは1行のみ
        JTextArea area = new JTextArea();
        area.setEditable(false);//編集不可
        //SELECTの結果をListで受け取る
        List<String> DVDs = DB.DVDList();
        //Listの先頭から末尾まで要素を取り出し
        for (String dvd : DVDs) {//Listから取り出した文字列bookを
        	//ドキュメントの末尾に追加
        	area.append(dvd + "\n");//\nは改行
        }
        //TOP戻るボタン
        JButton backBtn = new JButton("戻る");
        backBtn.addActionListener(e -> frame.showPanel("DVD"));
        
        //パネルに部品の追加
        add(new JScrollPane(area), BorderLayout.CENTER);//中央
    	add(backBtn, BorderLayout.SOUTH);//下
    }
}

   