import java.awt.*;
import java.awt.event.*;
import java.net.*;
import java.io.*;

public class GUIServer extends Frame implements ActionListener {

    TextField tf;
    Button send;
    Socket s;
    DataInputStream dis;
    DataOutputStream dout;

    GUIServer() {

        tf = new TextField();
        send = new Button("Send");

        setLayout(new FlowLayout());

        add(tf);
        add(send);

        send.addActionListener(this);

        setSize(400, 150);
        setTitle("Server");
        setVisible(true);

        try {
            ServerSocket ss = new ServerSocket(3333);

            s = ss.accept();

            dis = new DataInputStream(s.getInputStream());
            dout = new DataOutputStream(s.getOutputStream());

            ss.close();

            new Thread(() -> {
                try {
                    while (true) {
                        String msg = dis.readUTF();
                        System.out.println("Client: " + msg);
                    }
                } catch (Exception e) {
                    System.out.println(e);
                }
            }).start();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void actionPerformed(ActionEvent e) {
        try {
            String msg = tf.getText();

            dout.writeUTF(msg);
            dout.flush();

            tf.setText("");

        } catch (Exception ex) {
            System.out.println(ex);
        }
    }

    public static void main(String[] args) {
        new GUIServer();
    }
}