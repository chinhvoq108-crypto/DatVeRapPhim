package Server1; // CHÚ Ý: Khi copy sang Server 2, 3, 4, 5 thì nhớ sửa số ở dòng này nhé!

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

// Lớp tạo đối tượng kết nối đến một Server khác trong mạng phân tán
public class Connect extends Thread {

    String destination;
    int port;
    String serverName;
    Socket connection;
    DataOutputStream out;
    BufferedReader in;

    public Connect(String destination, int port, String serverName) {
        this.destination = destination;
        this.port = port;
        this.serverName = serverName;
    }

    public void connect() {
        try {
            connection = new Socket(destination, port);
            in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            out = new DataOutputStream(connection.getOutputStream());
            System.out.println("Đã kết nối tới " + serverName + " qua cổng " + port + ".");
        } catch (Exception e) {
            System.out.println("Lỗi kết nối: " + e);
        }
    }

    public void requestServer(String message) {
        try {
            System.out.println("Đang gửi thông điệp tới: " + serverName);
            // In ra nội dung gói tin Jeton (chứa dữ liệu Đặt vé)
            System.out.println("Nội dung: " + message.substring(message.lastIndexOf("%%") + 2));
            System.out.flush();
            out.writeBytes(message);
            out.write(13);
            out.write(10);
            out.flush();
            System.out.println();
        } catch (Exception e) {
            System.out.println("Lỗi gửi tin: " + e);
        }
    }

    public void shutdown() {
        try {
            connection.close();
        } catch (IOException ex) {
            System.out.println("Lỗi IO khi đóng socket!");
        }
    }

    public void run(String s) {
        requestServer(s);
        shutdown();
    }
}