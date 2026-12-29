package LambdaExpression;
import java.util.*;
public class MinandMaxmethod {
     public static void main(String[] args) {
    	 List<Integer> number=Arrays.asList(18,16,17);
    	 int min=number.stream()
    	 .min(Integer::compareTo)
    	 .orElseThrow();
    	 System.out.println(min);
    	 int max=number.stream()
    	    	 .max(Integer::compareTo)
    	    	 .orElseThrow();
    	    	 System.out.println(max);
    	    			 
     }
}
