package Com.Rev.Programs;

public class CallByValue {

	public static void main(String[] args) {
		int a=10;
		int b=a;
		b=20;
		System.out.println(a);
		System.out.println(b);
		//B is unaffected beacuse the value is copied--each has its own copy

	}

}
