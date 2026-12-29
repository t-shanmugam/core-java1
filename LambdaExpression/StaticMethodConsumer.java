package LambdaExpression;
import java.util.function.Consumer;
public class StaticMethodConsumer {
    static void display(String name) {
    	System.out.println(name);
    }
    public static void main(String[] args) {
    	Consumer<String> c=StaticMethodConsumer::display;
    	c.accept("java");
    }
}
