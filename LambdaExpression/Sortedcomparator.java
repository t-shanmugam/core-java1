package LambdaExpression;
import java.util.*;
public class Sortedcomparator {
     public static void main(String[] args) {
    	 List<Integer> number=Arrays.asList(16,18,4,45,3,8,9);
    	 number.stream()
    	 .sorted()
    	 .forEach(System.out::println);
    	 System.out.println("\n");
    	 number.stream()
    	 .sorted(Comparator.reverseOrder())
    	 .forEach(System.out::println);
     }
}
