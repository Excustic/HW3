package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// only.
	private double[] coefficients;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		coefficients = new double[] { 0.0 };
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * 
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.coefficients = coefficients.clone();
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient
	 * is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		int deg = coefficients.length - 1;
		while (deg > 0 && coefficients[deg] == 0.0) {
			deg--;
		}
		return deg;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		return coefficients.length > n ? coefficients[n] : 0;
	}

	// helper method
	private void copyArray(double[] src, double[] dest) {
		for (int i = 0; i < Math.min(src.length, dest.length); i++) {
			dest[i] = src[i];
		}
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it
	 * is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n > coefficients.length) {
			double[] tmp = coefficients;
			coefficients = new double[n + 1];
			copyArray(tmp, coefficients);
		}
		coefficients[n] = c;
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new
	 * polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int n = Math.max(getDegree(), polynomial.getDegree());
		double[] res = new double[n + 1];
		for (int i = 0; i <= n; i++) {
			res[i] = getCoefficient(i) + polynomial.getCoefficient(i);
		}
		return new Polynomial(res);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new
	 * polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] res = new double[getDegree() + 1];
		for (int i = 0; i < res.length; i++) {
			res[i] = getCoefficient(i) * a;
		}
		return new Polynomial(res);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double res = 0;
		int deg = getDegree();
		for (int i = 0; i <= deg; i++) {
			res += getCoefficient(i) * Math.pow(x, i);
		}
		return res;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		double[] res = new double[getDegree() + 1];
		for (int i = 1; i <= res.length; i++) {
			res[i - 1] = getCoefficient(i) * i; // e.g. x^2 -> 2x, 3x^4 -> 12x^3
		}
		return new Polynomial(res);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a
	 * local maximum)
	 * of this polynomial, according to this test: the value of the first derivative
	 * at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial dp_dx = getFirstDerivation();
		Polynomial d2p_dx2 = dp_dx.getFirstDerivation();
		return dp_dx.computePolynomial(x) == 0.0 && d2p_dx2.computePolynomial(x) != 0.0;
	}
}
