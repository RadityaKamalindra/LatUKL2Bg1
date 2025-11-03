package OneDay;
import java.util.Scanner;

public class Soal2point1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan Bilangan Bulat Positif: ");
        int bilangan = input.nextInt();

        double faktorial = 1;

        for (int i = 1; i <= bilangan; i++) {
                faktorial *= i;
        }
        System.out.println("Faktorial teko " + bilangan + " iku = " + faktorial);
    }
        }


