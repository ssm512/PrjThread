package ex01;

import java.awt.Toolkit;

class ShowTask implements Runnable {

	@Override
	public void run() { // run() 함수를 이용해서 thread 구현
		for (int i = 0; i < 5; i++) {
			System.out.println("탕");
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} // for end
	} // run () end
	
} // class ShowTask end

class BeepTask implements Runnable {

	@Override
	public void run() {
		Toolkit	toolkit	=	Toolkit.getDefaultToolkit();
		for (int i = 0; i < 5; i++) {
			toolkit.beep();
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} // for end
		
	}
	
} // class BeepTask end

public class BeepTaskThread {

	public static void main(String[] args) {
		Runnable	task1		=	new ShowTask();
		Thread		thread1		=	new	Thread(task1);
		thread1.start(  );
		
		Runnable	task2		=	new	BeepTask();
		Thread		thread2		=	new	Thread(task2);
		thread2.start(  );

	} // main end

} // class BeepTaskThread end
