import java.io.*;
import java.io.IOException;
import java.util.Scanner;

public class Count{
	public static void main(String args[]) {
		int lines=0;
		int words=0;
		int chrs=0;
		try{
			FileReader fl=new FileReader("Java1.txt");
			int data;
			while((data=fl.read())!=-1){
				chrs++;
				if(data==32){
				words++;	
				}else if(data==10){
				lines++;
				words++;
				}
			}
			if(!(lines==0 && words==0 && chrs==0)){
			lines++;
			words++;
			}
			System.out.println("Words:"+words);
			System.out.println("Characters:"+chrs);
			System.out.println("Lines:"+lines);
			fl.close();
		}catch(IOException e){
			System.out.println("Error !!");
		}
	}
}