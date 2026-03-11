public class Task5 {
    public static void main(String[] args) {
        int count = 0;
        for (int h =0; h<24; h++){
            for (int m =0; m<60; m++){
                int h1 = h/10;
                int h2 = h%10;
                int m1 = m/10;
                int m2 = m%10;
                if (h1==m2 && h2==m1){
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}
