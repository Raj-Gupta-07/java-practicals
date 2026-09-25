import java.io.*;

public class FileIO{
	public static void main(String arg[]) throws IOException{
		FileReader fr=new FileReader("Java1.txt");
		FileWriter fp=new FileWriter("Java2.txt");
		int ch;
		while((ch=fr.read())!=-1){
			fp.write((char)ch);
		}
		fp.close();
		fr.close();
	}
}