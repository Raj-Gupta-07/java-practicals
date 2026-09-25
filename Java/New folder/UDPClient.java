import java.net.*;
import java.io.*;

public class UDPClient {
    public static void main(String[] args) throws Exception {

        DatagramSocket ds = new DatagramSocket();

        InetAddress ip = InetAddress.getByName("localhost");

        BufferedReader br =
            new BufferedReader(new InputStreamReader(System.in));

        while (true) {

            // Send message to server
            System.out.print("Client: ");
            String msg = br.readLine();

            byte[] sendData = msg.getBytes();

            DatagramPacket sp =
                new DatagramPacket(
                    sendData,
                    sendData.length,
                    ip,
                    1234
                );

            ds.send(sp);

            if (msg.equalsIgnoreCase("bye"))
                break;

            // Receive server message
            byte[] receiveData = new byte[1024];

            DatagramPacket dp =
                new DatagramPacket(
                    receiveData,
                    receiveData.length
                );

            ds.receive(dp);

            String reply =
                new String(dp.getData(), 0, dp.getLength());

            System.out.println("Server: " + reply);

            if (reply.equalsIgnoreCase("bye"))
                break;
        }

        ds.close();
    }
}