package LambdaExpression;

public class Lemdaa {
	public static void main(String[] args) {
		Runnable r=()->{
			System.out.println("hello");
		};
		Thread t=new Thread();
		t.start();
		r.run();
	}

}
