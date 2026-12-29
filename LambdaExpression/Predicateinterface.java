package LambdaExpression;
import java.util.function.Predicate;
public class Predicateinterface {
	public static void main(String[] args) {
		Predicate<Integer> checkEven =n->n % 2==0;
		System.out.println(checkEven.test(16));
		System.out.println(checkEven.test(18));
	}

}
