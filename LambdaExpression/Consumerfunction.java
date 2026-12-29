package LambdaExpression;
import java.util.function.Consumer;
public class Consumerfunction {
	public static void main(String[] args) {
		Consumer<String> s=name->System.out.println("Student "+ name);
		s.accept("shanmugam");
	}

}
