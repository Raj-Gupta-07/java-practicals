import java.net.*;
import java.io.*;

public class UDPServer {
    public static void main(String[] args) throws Exception {

        DatagramSocket ds = new DatagramSocket(1234);

        byte[] receiveData = new byte[1024];
        byte[] sendData;

        BufferedReader br =
            new BufferedReader(new InputStreamReader(System.in));

        while (true) {

            // Receive message from client
            DatagramPacket dp =
                new DatagramPacket(receiveData, receiveData.length);

            ds.receive(dp);

            String msg = new String(dp.getData(), 0, dp.getLength());
            System.out.println("Client: " + msg);

            if (msg.equalsIgnoreCase("bye"))
                break;

            // Send message to client
            System.out.print("Server: ");
            String reply = br.readLine();

            sendData = reply.getBytes();

            DatagramPacket sp =
                new DatagramPacket(
                    sendData,
                    sendData.length,
                    dp.getAddress(),
                    dp.getPort()
                );

            ds.send(sp);

            if (reply.equalsIgnoreCase("bye"))
                break;
        }

        ds.close();
    }
}