class Account{
	int balance=1000;
	
	synchronized void Deposit(int amount){
		if(amount<=0){
			System.out.println("Invalid amount !!");
		}else{
			balance+=amount;
			System.out.println(amount+" deposited successfully !!");
		}
	}
	}

class DepThread extends Thread{
	Account a;
	int amount;
	DepThread(Account a,int amount){
		this.a=a;
		this.amount=amount;
	}
	public void run(){
		a.Deposit(amount);
	}
}


public class qesssix{
	public static void main(String arg[]) throws InterruptedException{
		Account ac=new Account();
		DepThread t1=new DepThread(ac,500);
		DepThread t2=new DepThread(ac,1200);
		t1.setPriority(Thread.MAX_PRIORITY);
		t2.setPriority(Thread.MIN_PRIORITY);
		t1.start();
		t2.start();
		//System.out.print(ac.balance);
		
	}
}