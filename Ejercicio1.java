import java.util.Scanner;

public class Ejercicio1 
{
    public static void main(String[] args) 
    {
        Scanner leer = new Scanner (System.in);
        final double PI = 3.141592654;
        double Area, r, h;
        
        System.out.println("\n*** Calcular el area de un cilindro ***\n");
        System.out.print("Ingrese el radio del cilindro: ");
        r = leer.nextDouble();
        System.out.print("Ingrese la altura del cilindro: ");
        h = leer.nextDouble();
        Area = 2*PI*r*(r + h);
        System.out.println("El area del cilindro es: " + Area);
    }
    
}
