package il.ac.tau.cs.software1.riddle.a;

/**
 * Question 7: change only the code inside printA().
 */
public class A {

	private B b;

	public A(B b) {
		this.b = b;
	}

	public void printA() {
		System.out.println("A1");
		System.out.println(b.getIPlus() - 1); // Assuming b.i is allowed to be modified, and we don't care about its
												// state after this call.
		System.out.println("A2");
	}
}
