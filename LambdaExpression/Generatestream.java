package LambdaExpression;
import java.util.stream.*;
public class Generatestream {
	public static void main(String[] args) {
		Stream.generate(()->"java")
		.limit(5)
		.forEach(System.out::println);
	}

}
