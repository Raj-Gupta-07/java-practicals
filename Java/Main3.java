import java.util.*;
public class Main23{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		try{
			System.out.print("Enter name:");
			String name=sc.nextLine();
			int[] marks = new int[3];
			for (int i = 0; i <marks.length; i++) {
                		System.out.print("Enter marks for subject " + (i + 1) + ": ");
                		marks[i] = sc.nextInt();
            		}
            		System.out.println("Name:"+name);
			for (int i = 0; i <marks.length; i++) {
                		System.out.println("Subject" + (i + 1) + ": "+marks[i]);
            		}
			try{
			int numberOfSubjects = marks.length;

            		int average = (marks[0] + marks[1] + marks[2])/numberOfSubjects;
			            	System.out.println("Average Marks = " + average);
			}
			catch(ArithmeticException e){
				System.out.print("Subject no. not be zero.");
			}




		}
		catch(InputMismatchException e){
		System.out.print("Only integer value eg.76,78,57");
		}
		finally {
            		sc.close();
        	}
	}
}