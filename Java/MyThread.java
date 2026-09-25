class BankAccount{
	int balance=10000;
	synchronized void withdraw(int amount){
		if(amount<=balance){
			balance-=amount;
			System.out.println(amount+"  withdrawn !!");
		}else{
			System.out.println("Insufficent balance !!");
		}
	}
}

class myThread extends Thread{
	BankAccount b;
	int amount;
	myThread(BankAccount a,int amount){
		b=a;
		this.amount=amount;
	}
	public void run(){
		b.withdraw(amount);
	}
		
}

public class MyThread{
	public static void main(String arg[]) throws InterruptedException{
		BankAccount b=new BankAccount();
		myThread t1=new myThread(b,7000);
		myThread t2=new myThread(b,5000);
		t1.start();
		t2.start();
		t2.join();
		System.out.println("Final balance:"+b.balance);
	}
}