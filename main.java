import java.util.Scanner;

public class faktöriyelhesaplama {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("faktöriyel sayısı :");
        int n = scan.nextInt();
        int total = 1;

        for(int i = 1; i <= n; i++){
            total = total * i;
        }
        System.out.println("sonuç : "+ total);
    }



}
