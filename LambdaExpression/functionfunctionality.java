package LambdaExpression;
import java.util.function.Function;
public class functionfunctionality {
	public static void main(String[] args) {
		Function<Integer,Integer> s=n->n*n;
		System.out.println(s.apply(10));
		System.out.println(s.apply(9));
	}
}
