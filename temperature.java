import java.util.Scanner;
import java.io.*;

public class temperature {
    public static void main(String[] args) {
        int temperatura;

        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese Temperatura:");
        temperatura = sc.nextInt();
        if (temperatura > 30) {
            System.out.println("Hace calor");
        } else {
            System.out.println("Temperatura normal");
        }
    }

}