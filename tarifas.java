import java.util.Scanner;

public class tarifas {
    public static void main(String[] args) {
    
try (Scanner sc = new Scanner (System.in)) {

    System.out.println("Inicia la primer letra en mayúscula!");
    System.out.println("¿A qué ciudad te diriges? ");

    String ciudad = sc.next();

    if (ciudad.equals("Managua")){
        System.out.println("Tarifa A");
        int tarifa_a = 50;
        System.out.println("El precio a esta ciudad es de : " + tarifa_a);
    }

    else if (ciudad.equals("Granada")){
        System.out.println("Tarifa B");
        int tarifa_b = 75;
        System.out.println("El precio a esta ciudad es de : " + tarifa_b);
    }

    else if (ciudad.equals("Leon")){
        System.out.println("Tarifa C");
        int tarifa_c = 100;
        System.out.println("El precio a esta ciudad es de : " + tarifa_c);
    }

    else {
        System.out.println("Ciudad no identificada");
    }

    }

    }
}