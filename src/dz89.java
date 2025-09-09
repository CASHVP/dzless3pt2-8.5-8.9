import java.util.Scanner;

public class dz89 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int ocenka = 0;

        for (int i = 1; i <= 18; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.println("Vvedite ocenky");
                ocenka= sc.nextInt();
            }
            System.out.println(" Ученик "+i+" Предмет "+" Оценка "+ocenka);
        }
    }
}
