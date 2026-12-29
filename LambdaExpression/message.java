package LambdaExpression;
interface Message1{
	void display(String name);
}
public class message{
	public static void main(String[] args) {
		Message1 m=name->{
			System.out.println("Welcome to "+name);
		};
		m.display("java");
	}
}