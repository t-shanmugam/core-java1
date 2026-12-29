package stringapi;
public class Finallymethod {
	public static void main(String[] args) {
		try {
			int a=81/9;
			System.out.println(a);
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("code complete");
		}
		
	}

}
