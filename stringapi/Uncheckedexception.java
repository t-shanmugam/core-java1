package stringapi;
public class Uncheckedexception {
	public static void main(String[] args) {
		try {
			int a=10;
			int b=0;
			int s=a/b;
			System.out.println(s);
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}

}
