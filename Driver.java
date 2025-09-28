public class Driver {
public static void main(String [] args) {
Polynomial p = new Polynomial(new double[]{1, 2, 3}, new int[]{1, 2, 3});
        Polynomial t = new Polynomial(new double[]{1, 1, 1}, new int[]{1, 2, 3});
        Polynomial p_t = p.multiply(t);
        System.out.println(p_t);
}
}