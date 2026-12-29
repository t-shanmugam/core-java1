package LambdaExpression;
import java.util.*;
public class Arraylist {
	public static void main(String[] args) {
		List<Integer>number=Arrays.asList(10,18,20,45);
		number.stream()
		.filter(n->n>10 )
		.forEach(System.out::println);
	}

}
