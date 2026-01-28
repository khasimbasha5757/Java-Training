package MultiThreading;
import java.util.*;
class Test implements Runnable{
		@Override
		public void run() {
			// TODO Auto-generated method stub
//			System.out.println("Thread is running");
			System.out.println(Thread.currentThread().getName());
			for(int i=0;i<=5;i++) {
				System.out.println(i);
			}
		}
}
