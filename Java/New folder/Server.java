import java.io.*;
import java.net.*;
public class Server{

	public static boolean isThreeDigitArmstrong(int number) {
        	int originalNumber = number;
        	int sum = 0;

        	while (number != 0) {
            		int remainder = number % 10;
            		sum += (remainder * remainder * remainder); 
            		number /= 10;
        	}

        	return sum == originalNumber;
    	}

	public static void main(String arg[]) throws Exception{
		ServerSocket ss=new ServerSocket(6666);
		Socket s=ss.accept();
		DataInputStream dis=new DataInputStream(s.getInputStream());
		int num=(int)dis.readInt();
		System.out.println("Recieved number:"+num);
		if(isThreeDigitArmstrong(num)){
			System.out.println(num+" is a armstrong");
		}else{
			System.out.print(num+" is not a armstrong");
		}
		ss.close();
	}
}