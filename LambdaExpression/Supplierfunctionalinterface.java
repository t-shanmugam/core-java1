package LambdaExpression;
import java.util.function.Supplier;
import java.util.Random;
public class Supplierfunctionalinterface {
	public static void main(String[] args) {
		Supplier<Integer>random=() ->new Random().nextInt(1000);
		System.out.println(random.get());
	}

}
