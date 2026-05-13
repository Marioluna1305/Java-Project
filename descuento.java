import java.util.Scanner;

public class descuento {
    public static void main(String[] args) {

    Scanner sc = new Scanner (System.in);

    System.out.println ("¿Cuál es el total? ");
    
    int descuento = sc.nextInt();

    if (descuento > 2000) {

    double des = descuento * 0.1;
    double new_total = descuento - des;

    System.out.println("Your total now is : " + new_total);
    }

    else {
        System.out.println("No aplica a descuento lol");
    }

    }    
}
