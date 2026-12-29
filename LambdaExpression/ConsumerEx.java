package LambdaExpression;
import java.util.function.Consumer;
public class ConsumerEx {
	public static void main(String[] args) {
		Consumer<String> s1=name->System.out.println("Student: "+name);
		Consumer<Integer> s2=marks->System.out.println("Marks: " +marks);
		s1.accept("sagar");
		s2.accept(89);
	}

}
