class MyThreadTrans implements Runnable{
	public void run(){
	try{
	Thread.sleep(500);
	System.out.println("Thread1:Card Inserted");
	Thread.sleep(1000);
	System.out.println("Thread1:Pin verified");
	Thread.sleep(1000);
	System.out.println("Thread1:Transaction Processing");
	}catch(InterruptedException e){
	}}
}
class MyThreadNotify implements Runnable{
	public void run(){
	try{
	Thread.sleep(500);
	System.out.println("Thread2:Checking Balance");
	Thread.sleep(1000);
	System.out.println("Thread2:Amount Debited");
	Thread.sleep(1000);
	System.out.println("Thread2:SMS Sent");
	}catch(InterruptedException e){
	}
}
}
public class qessfive{
	public static void main(String arg[]) throws InterruptedException{
		MyThreadTrans t1=new MyThreadTrans();
		MyThreadNotify t2=new MyThreadNotify();
		Thread thread1= new Thread(t1);
		Thread thread2= new Thread(t2);
		System.out.println("Threads started:");
		thread1.start();	
		thread1.join();
		thread2.start();	
	}
}
