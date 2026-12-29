package stringapi;
public class Exceptionthrow {
	public static void main(String[] main) {
		int age=19;
		if(age<18) {
			throw new ArithmeticException("Not eligible to vote");
		}
		System.out.println("Eligible to vote");
	}
}
