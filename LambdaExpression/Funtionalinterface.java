package LambdaExpression;
@FunctionalInterface
interface Message3{
	void show();
}
public class Funtionalinterface{
	public static void main(String[] args) {
		Message3 m=new Message3() {
			public void show() {
				System.out.println("i am sagar");
			}
		};
		m.show();
	}
}

