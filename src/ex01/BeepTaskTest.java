package ex01;

import java.awt.Toolkit;

public class BeepTaskTest {

	public static void main(String[] args) throws InterruptedException {
		
		for (int i = 0; i < 5; i++) {
			try {
				System.out.println("탕");
				//throw new InterruptedException("메롱"); // 에러를 만들어라고
				Thread.sleep(500);	// 0.5초 대기
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}	
		} // for end
		
		Toolkit		toolkit		=	Toolkit.getDefaultToolkit();	
		for (int i = 0; i < 5; i++) {
			toolkit.beep();
			Thread.sleep(500);
		}

	} // main end

} // class BeepTaskTest end
