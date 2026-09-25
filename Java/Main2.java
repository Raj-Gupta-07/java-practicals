import java.util.*;
public class Main2{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		try{
			int[] marks = new int[3];
			for (int i = 0; i < 3; i++) {
                		System.out.print("Enter marks for subject " + (i + 1) + ": ");
                		marks[i] = sc.nextInt();
            		}

            	//int test = marks[3];
            	int numberOfSubjects = 3;

            	int average = (marks[0] + marks[1] + marks[2])/numberOfSubjects;

            	System.out.println("Average Marks = " + average);

		}
		catch(InputMismatchException e){
		System.out.print("Only integer value eg.76,78,57");
		}
		catch(ArithmeticException e){
		System.out.print("Subject not be 0");
		}
		catch(ArrayIndexOutOfBoundsException e) {
            	System.out.println("Error: Invalid index used to access the marks array.");
       		}
		catch(NumberFormatException e) {
            	System.out.println("Error: The entered string cannot be converted into an integer.");
        	}
		finally {
            		sc.close();
        	}
	}
}