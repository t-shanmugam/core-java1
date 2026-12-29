package LambdaExpression;
import java.util.function.Predicate;
public class Andmethod {
	public static void main(String[] args) {
		Predicate<Integer> a1=n->n>10;
		Predicate<Integer> a2=n->n<30;
		System.out.println(a1.and(a2).test(18));
		System.err.println(a1.or(a2).test(16));
		System.out.println(a1.negate().test(25));
	}

}
