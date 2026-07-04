package pac1;

import java.awt.BorderLayout;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class CustomerListPanel extends JPanel {
    public CustomerListPanel(MainFrame frame) {
        //レイアウト追加
        setLayout(new BorderLayout());
        //複数行のテキストを入出力できるコンポーネント
        //JTextFeildは1行のみ
        JTextArea area = new JTextArea();
        area.setEditable(false);//編集不可
        //SELECTの結果をListで受け取る
        List<String> Customers = DB.customerList();
        //Listの先頭から末尾まで要素を取り出し
        for (String customer : Customers) {
        	//ドキュメントの末尾に追加
        	area.append(customer + "\n");//\nは改行
        }
        //TOP戻るボタン
        JButton backBtn = new JButton("戻る");
        backBtn.addActionListener(e -> frame.showPanel("MEMBER"));
        
        //パネルに部品の追加
        add(new JScrollPane(area), BorderLayout.CENTER);//中央
    	add(backBtn, BorderLayout.SOUTH);//下
    }
}

   