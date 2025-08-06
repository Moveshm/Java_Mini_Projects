import java.util.Scanner;

class Timer implements Runnable{
	
	int input;

	@Override
	public void run() {
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter the Number to count: ");
		
		 input=scan.nextInt();
		 
		 for(int i=input;i>=0;i--) {
			 System.out.println(i);
			 try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				System.out.print("Couter time is interrupted");
			}
		 }
		 System.out.println("Time's Up");
		 
		
	}
	
}



public class TimerCounter{

	public static void main(String[] args) {
		
		
		Timer coun = new Timer();
		
		
		Thread t1 = new Thread(coun);
		
		t1.start();
		
		
		
	}
}
