package Client1;

import javax.swing.*;
import java.awt.event.*;

public class Client extends JFrame {

    private JFrame mainFrm;
    private JTabbedPane tab;

    public Client() {

        mainFrm = new JFrame("Hệ thống Đặt vé Rạp chiếu phim");
        mainFrm.setSize(420, 520);

        tab = new JTabbedPane();

        tab.addTab("Đặt - Hủy vé", new ActPark());
        tab.addTab("Sơ đồ Rạp", new View());

        mainFrm.add(tab);
        mainFrm.setVisible(true);
        mainFrm.setResizable(false);
    }

    public static void main(String args[]) {

        // ✅ CHUẨN SWING (tránh lỗi UI)
        SwingUtilities.invokeLater(() -> {
            Client app = new Client();
            app.addWindowListener(new WindowAdapter() {
                public void windowClosing(WindowEvent e) {
                    System.exit(0);
                }
            });
        });
    }
}