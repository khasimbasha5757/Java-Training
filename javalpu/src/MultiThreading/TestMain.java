package MultiThreading;

public class TestMain {
		public static void main(String[] args) throws Exception{
			Test t1=new Test();
			Test t2=new Test();
			Thread t=new Thread(t1);
			Thread tt=new Thread(t2);
//			t1.run();
			t.start();
			t.join();
//			t.sleep(1500);
//			t2.run();
			tt.start();
}
}