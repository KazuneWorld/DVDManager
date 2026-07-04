package pac1;

import java.awt.CardLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class MainFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel cardPanel;

    public MainFrame() {
        setTitle("DVDフレーム");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600, 400);

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        // すべての機能パネルを登録
        cardPanel.add(new TopPanel(this), "TOP");
        cardPanel.add(new UserPanel(this), "USER");
        cardPanel.add(new StaffPanel(this), "STAFF");
        cardPanel.add(new LendPanel(this), "LEND");
        cardPanel.add(new ReturnPanel(this), "RETURN");
        cardPanel.add(new MemberPanel(this), "MEMBER");
        cardPanel.add(new UpdateMemberPanel(this), "UPDATEMEMBER");
        cardPanel.add(new DeleteMemberPanel(this), "DELETEMEMBER");
        cardPanel.add(new AddMemberPanel(this), "ADDMEMBER");
        cardPanel.add(new DVDPanel(this), "DVD");
        cardPanel.add(new UpdateDVDPanel(this), "UPDATEDVD");
        cardPanel.add(new DeleteDVDPanel(this), "DELETEDVD");
        cardPanel.add(new AddDVDPanel(this), "ADDDVD");
       
        cardPanel.add(new StockListPanel(this), "LIST");
        cardPanel.add(new StockListPanel2(this), "LIST2");
        
        cardPanel.add(new CustomerListPanel(this), "CLIST");
        cardPanel.add(new DVDListPanel(this), "DLIST");
        
        cardPanel.add(new SQLPanel(this), "SQL");
        
        add(cardPanel);
        setVisible(true);
    }

    public void showPanel(String name) {
        cardLayout.show(cardPanel, name);
    }
}

