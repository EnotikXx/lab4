public class Task4 {
    public static void main(String[] args) {
        int n = 10;
        int fact = 1;
        for (int i = 1; i<=n; i++){
            fact = fact*i;
        }
        System.out.println(fact);
        int w = 1;
        int factw = 1;
        while (w<=n){
            factw = factw * w;
            w++;
        }
        System.out.println(factw);
    }
}
