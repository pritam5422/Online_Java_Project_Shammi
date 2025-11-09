package javaPackage;

public class Loop2 {
	public static void main(String[] args) {

		Object a[] = { "Selenium", 10.5, 3 < 5, 'p', 27 };

		for (Object b : a) {
			System.out.println(b);
		}
		
		System.out.println(a[0]);

	}
}
