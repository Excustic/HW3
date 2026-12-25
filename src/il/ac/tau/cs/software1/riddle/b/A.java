package il.ac.tau.cs.software1.riddle.b;

/**
 * Question 8: complete the code of printA, printA2 and printA3,
 * without changing B and C.
 */
public class A {

	private B b;

	public A(B b) {
		this.b = b;
	}

	public static void printA(B b) {
		B b = new B(b, ""); // apparently B _ = new B(..) breaks tests because of Java version mismatch
	}

	public void printA2() {
		B.foo(b);
	}

	public static void printA3(A a) {
		a.b.methodB(null);
	}

}
