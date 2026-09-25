class MyThread extends Thread {

    public void run() {

        for(int i = 1; i <= 11; i++) {
            System.out.println(i);
		try{
			Thread.sleep(2000);
		}catch(InterruptedException e){
			System.out.println(e);
		}
        }
    }

    public static void main(String[] args) {

        MyThread t1 = new MyThread();
	MyThread t2 = new MyThread();
	t2.setName("Hello");
        System.out.print(t2.getPriority());
    }
}