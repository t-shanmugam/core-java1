package LambdaExpression;
import java.util.*;
import java.util.stream.Collectors;
public class Streamcollector {
	public static void main(String[] args) {
		List<Integer> number=Arrays.asList(10,24,30,45);
	    String result=number.stream()
		.filter(n->n >24)
		.map(String::valueOf)
		.collect(Collectors.joining(" "));
	System.out.println(result);
		
	}

}

