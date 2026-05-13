import java.util.Scanner;
// Llamamos a la libreria Scanner para leer el input

public class distance {
   // Definimos la clase

   public static void main(String[] args){

   int distance;

   Scanner sc = new Scanner(System.in);

   System.out.println("Enter the distance in kilometers: ");

   distance = sc.nextInt();

   if (distance < 5) {
      System.out.println("Mototaxi");
   }
   else {
      System.out.println("Bus");
   }
   }
   } 

