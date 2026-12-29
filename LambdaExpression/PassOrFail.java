package LambdaExpression;
import java.util.function.Predicate;
public class PassOrFail {
	public static void main(String[] args) {
		Predicate<Integer> result=marks->marks>=60;
		System.out.println("student 1:"+ result.test(70));
		System.out.println("student 2:"+ result.test(18));
	}

}
