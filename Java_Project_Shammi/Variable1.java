package javaPackage;

public class Variable1 {

	int data = 5; // Global Variable
	static int f = 3; // Static Variable

	public static void main(String[] args) {
		int n = 5;
		float l = n;
		System.out.println(n); // int 5
		System.out.println(l); // float 5.0

		// Array
		int a[] = { 1, 2, 3, 4, 5 }; // Int Array
		System.out.println(a[3]);

		String s[] = { "Pritam", "Khushi" }; // String Array
		System.out.println(s[0]);

		Object c[] = { 1, 2, "Pritam", 'a', 3 > 12, 10.5 }; // Object Array (all Datatype)

		System.out.println(c[4]); // "String", 'Char'

		int x = 100;
		System.out.println(x);

		int y;
		y = x;
		System.out.println(y);
	}

	static int k = 7; // Static Variable

}
