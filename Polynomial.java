import java.io.File;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
public class Polynomial {
    private double[] coefficients;
    private int[] exponents;

    public Polynomial(){
        this.coefficients = new double[]{0};
        this.exponents = new int[]{0};
    }
    public Polynomial(double[] coefficients, int[] exponents){
        this.coefficients = new double[coefficients.length];
        this.exponents = new int[exponents.length];
        for(int i = 0; i < coefficients.length; i++) this.coefficients[i] = coefficients[i];
	for(int i = 0; i < exponents.length; i++) this.exponents[i] = exponents[i];
    }
    public Polynomial(File file) throws FileNotFoundException{
	Scanner sc = new Scanner(file);
	String line = sc.nextLine();
	sc.close();
	int terms = 1;
	for (int i = 1; i < line.length(); i++) {
            if (line.charAt(i) == '+' || line.charAt(i) == '-') terms++;
        }
	coefficients = new double[terms];
        exponents = new int[terms];

        int idx = 0;
        int start = 0;
        for (int i = 1; i <= line.length(); i++) {
            if (i == line.length() || line.charAt(i) == '+' || line.charAt(i) == '-') {
                String term = line.substring(start, i);

                int xIndex = term.indexOf('x');
                if (xIndex == -1) {
                    
                    coefficients[idx] = Double.parseDouble(term);
                    exponents[idx] = 0;
                } else {
                    
                    String coeffStr = term.substring(0, xIndex);
                    if (coeffStr.equals("") || coeffStr.equals("+")) coeffStr = "1";
                    else if (coeffStr.equals("-")) coeffStr = "-1";
                    coefficients[idx] = Double.parseDouble(coeffStr);

                    
                    String expStr = term.substring(xIndex + 1);
                    exponents[idx] = expStr.equals("") ? 1 : Integer.parseInt(expStr);
                }

                idx++;
                start = i;
            }
        }	

	
	
	
	}
    public Polynomial add(Polynomial arr){
        int length = arr.coefficients.length + this.coefficients.length;
        int ans_exponents[] = new int[length];
	double ans_coefficients[] = new double[length];
       	for(int i = 0; i < arr.coefficients.length; i++){
		int flag = 0;
		for(int j = 0; j < this.coefficients.length; j++){
			if(arr.exponents[i] == this.exponents[j]){
				ans_exponents[i] = arr.exponents[i];
				ans_coefficients[i] = arr.coefficients[i] + this.coefficients[j];
				flag = 1;
			}
		}
		if(flag == 0){
			ans_exponents[i] = arr.exponents[i];
			ans_coefficients[i] = arr.coefficients[i];
		}

	}
	//considering our array now
	for(int i = arr.exponents.length; i < length; i++){
		ans_exponents[i] = -1;
	}
	for(int i = 0; i < this.exponents.length; i++){
		int flag = 1;
		for(int j = 0; j < arr.exponents.length; j++){
			if(this.exponents[i] == arr.exponents[j]) flag = 0;
		}
		if(flag == 1){
			for(int k = 0; k < length; k++){
				if(ans_exponents[k] == -1){
					ans_exponents[k] = this.exponents[i];
					ans_coefficients[k] = this.coefficients[i];
					break;
				}
			}
		}
	}
	//removing 0 coefficients and -1 exponents
	int count = 0;
	for (int i = 0; i < length; i++) {
    		if (ans_coefficients[i] != 0 && ans_exponents[i] != -1) count++;
	}
	int[] true_ans_e = new int[count];
	double[] true_ans_c = new double[count];
	int p = 0;
	for(int i = 0; i < length; i++){
		if(ans_coefficients[i] == 0 || ans_exponents[i] == -1) continue;
		true_ans_e[p] = ans_exponents[i];
		true_ans_c[p] = ans_coefficients[i];
		p++;
	}
        return new Polynomial(true_ans_c, true_ans_e);
    }
    public double evaluate(double x){
        double sum = 0;
        double temp = x;
        for(int i = 0; i < this.coefficients.length; i++){
            int count = 0;
            while(count < this.exponents[i]){
                count++;
                x *= temp;
            }
            x/=temp;
            sum += this.coefficients[i] * x;
            x = temp;
        }
        return sum;
    }
    public boolean hasRoot(double x){
        if(evaluate(x) == 0) return true;
        return false;
    }
    public Polynomial multiply(Polynomial arr){
	int n = arr.exponents.length;
	int m = this.exponents.length;
	int[] ans_exp = new int[n*m];
	double[] ans_cof = new double[n*m];
	int p = 0;
	for(int i = 0; i < n; i++){
		for(int j = 0; j < m; j++){
			ans_exp[p] = arr.exponents[i] + this.exponents[j];
			ans_cof[p] = arr.coefficients[i] * this.coefficients[j];
			p++;
		}
	}
	int[] res_exp = new int[n*m];
	double[] res_cof = new double[n*m];
	for(int i = 0; i < n * m; i++){
		res_exp[i] = -1;
		res_cof[i] = 0;
	}
	int idx = 0;
	for(int i = 0; i < n * m; i++){
		int flag = 1;
		int f = 0;
		for(int k = 0; k < res_exp.length; k++){
			if(res_exp[k] == ans_exp[i]) f = 1;
		}
		if(f == 1) continue;
		for(int j = i + 1; j < n * m; j++){
			if(ans_exp[i] == ans_exp[j]){
				
				res_exp[idx] = ans_exp[i];
				res_cof[idx] += ans_cof[i] + ans_cof[j];
				flag = 0;
			}
		}
		if(flag == 1){
			res_exp[idx] = ans_exp[i];
			res_cof[idx] = ans_cof[i];
		}
		idx++;
	}
	int c = 0;
	for(int i = 0; i < n * m; i++){
		if(res_exp[i] != -1) c++;
	}
	int[] true_val = new int[c];
	double[] true_cof = new double[c];
	int j = 0;
	for(int i = 0; i < n * m; i++){
		if(res_exp[i] == -1) continue;
		true_val[j] = res_exp[i];
		true_cof[j] = res_cof[i];
		j++;
	}
	return new Polynomial(true_cof, true_val);
	
    }
	public void saveToFile(String filename) throws IOException{
		StringBuilder s = new StringBuilder();

		for(int i = 0; i < this.coefficients.length; i++){
			if(s.length() > 0) {
				s.append(coefficients[i] > 0 ? "+" : "");
			}
			s.append(coefficients[i]);
			if(exponents[i] != 0){
				s.append("x");
				s.append(exponents[i]);
			}

		}
		FileWriter fw = new FileWriter(filename);
		fw.write(s.toString());
		fw.close();

	}


}