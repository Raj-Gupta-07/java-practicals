import java.io.*;
import java.net.*;
public class Client2{
	public static void main(String arg[]) throws Exception{
		Socket s=new Socket("localhost",6666);
		DataInputStream din=new DataInputStream(s.getInputStream());
		DataOutputStream dout=new DataOutputStream(s.getOutputStream());
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));    
		String str="",str2="";  
			while(!str.equals("stop")){ 
			str=br.readLine();   
			dout.writeUTF(str);  
			dout.flush();  
			str2=din.readUTF();  
			System.out.println("server says: "+str);  
		}  
		din.close();  
		s.close();  
	}
}