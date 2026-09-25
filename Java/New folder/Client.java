import java.io.*;
import java.net.*;
public class Client{
	public static void main(String arg[]) throws Exception{
		Socket s=new Socket("localhost",6666);
		DataOutputStream dout=new DataOutputStream(s.getOutputStream());
		dout.writeInt(129);
		dout.flush();
		s.close();
	}
}