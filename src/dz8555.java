public class dz8555 {
    public static void main(String[] args) {
        //8.5. Напечатать полную таблицу сложения в виде:

        for (int i = 1; i <= 9; i++) {
            for (int j = 1; j <= 9; j++) {
                System.out.print(i + " + " + j + " = " + (i + j) + "      ");
            }
            System.out.println();
        }
    }}