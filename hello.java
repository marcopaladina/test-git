public class hello {
	public static void main(String[] args) {
		if(args != null && args.length > 0) {
			System.out.println(args[0]);
		} else {
			System.out.println("no args");
		}
	}
}
