public class Polynomial {
	private double[] coefficients;

	public Polynomial(){
		this.coefficients = new double[]{0};
	}
	public Polynomial(double[] coefficients){
		this.coefficients = new double[coefficients.length];
		for(int i = 0; i < coefficients.length; i++) this.coefficients[i] = coefficients[i];
	}
	public Polynomial add(Polynomial arr){
		int length = Math.max(arr.coefficients.length, this.coefficients.length);
		double ans[] = new double[length];
		for(int i = 0; i < length; i++){
			if(i >= this.coefficients.length) ans[i] += arr.coefficients[i];
			else if(i >= arr.coefficients.length) ans[i] += this.coefficients[i];
			else {
				ans[i] = this.coefficients[i] + arr.coefficients[i];
			}

		}
		return new Polynomial(ans);
	}
	public double evaluate(double x){
		double sum = this.coefficients[0];
		double temp = x;
		for(int i = 1; i < this.coefficients.length; i++){
			sum += this.coefficients[i] * x;
			x *= temp;
		}
		return sum;
	}
	public boolean hasRoot(double x){
		if(evaluate(x) == 0) return true;
		return false;
	}


}