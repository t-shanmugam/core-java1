package LambdaExpression;
import java.util.stream.*;
import java.util.*;
public class Filterusingarray {
     public static void main(String[] args) {
    	 List<Integer> numbers=Arrays.asList(10,16,18,33,25,15);
    	 numbers.stream()
    	 .filter(n->n%2==0)
    	 .forEach(System.out::println);
     }
}
