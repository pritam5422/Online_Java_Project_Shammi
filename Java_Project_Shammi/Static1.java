package javaPackage;

public class Static1 {

	int x = 5;
	static int y = 10;

	public void a() {
		int x = 10;
		System.out.println(x);
	}

	static int b = 6;

	public void b() {
		int c = 10;
		System.out.println(c);
	}

	public static void main(String[] args) {
		Static1 s1 = new Static1();
		s1.a();
		System.out.println(s1.b);
		System.out.println(b);
		
	}
}
