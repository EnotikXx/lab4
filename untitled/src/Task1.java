public class Task1 {
    public static void main(String[] args) {
        for (int i = 500; i <= 650; i=i+10){
                System.out.print(i+" ");
        }
        System.out.println("= For");
        int j = 500;
        while (j<=650){
            System.out.print(j+" ");
            j=j+10;
        }
        System.out.println("= While");
        int k = 500;
        do {
            System.out.print(k+" ");
            k=k+10;
        }while (k<=650);
        System.out.println("= Do-while");
    }
}