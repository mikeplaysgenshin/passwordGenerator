import java.util.Random;
public class passwordGenerator {
	Random rnd = new Random();
	private int digit;
	private String prefix;
	private String password;
	private int Count=0;
	public	passwordGenerator(int indigit,String inprefix) {
		if(digit<0) {
			System.out.println("Fatal Error");
			System.exit(0);
		}else {
			digit=indigit;
			prefix=inprefix;
		}
	}
	public	passwordGenerator(int indigit) {
		if(digit<0) {
			System.out.println("Fatal Error");
			System.exit(0);
		}else {
			digit=indigit;
			prefix="A";
		}
	}
		public String pwGen() {
			int dignum=(int)Math.pow(10,digit-1);
			int n =dignum +rnd.nextInt(9*dignum);
			Count+=1;
			return prefix+"."+n;
		}
		public int pwCount() {
			return Count;
		}
}
