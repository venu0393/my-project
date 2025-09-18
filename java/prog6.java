public class prog6 {
    public static void main(String[] args) {
        System.out.println("Factorial of 5 = " + fact(5));
    }
    static int fact(int n){ return (n==0)?1:n*fact(n-1); }
}
