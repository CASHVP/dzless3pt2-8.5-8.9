public class dz85 {
    public static void main(String[] args) {
// 8.6. Напечатать полную таблицу сложения в виде:

        int a = 1;
        int b = 2;
        int c = 9;
        for (int i = 1; i <= 10; i++) {
            int sum = a + i;
            System.out.println(a + " + " + i + " = " + sum);
        }
        System.out.println("....");
        for (int j = 1; j <= 10; j++) {
            int sum2 = b + j;

            System.out.println(b + " + " + j + " = " + sum2);
        }
        System.out.println("....");

        for (int k = 1; k <= 10; k++) {
            int sum3 = c + k;
            System.out.println(c + " + " + k + " = " + sum3);
        }
    }
}
