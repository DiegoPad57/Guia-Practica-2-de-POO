import java.util.Scanner;

public class Ejercicio4 
{
    public static void main(String[] args) 
    {
        Scanner leer = new Scanner (System.in);
        
        int cantidad;
        double total = 0, totalDescuento, precio, descuento = 0;
        char Seguir;
        
        do{
            System.out.print("\nIngrese la cantidad del producto: ");
            cantidad = leer.nextInt();
            System.out.print("Ingrese el precio unitario del producto: ");
            precio = leer.nextDouble();
            
            total += cantidad * precio;
            
            System.out.print("\nDesea seguir ingresando algun otro producto? (s/n): ");
            Seguir = leer.next().charAt(0);
        } while (Seguir == 's' || Seguir == 'S');
        
        if (total >= 20 && total <= 35)
        {
            descuento = 0.05 * total;
        } else if (total >= 36 && total <= 50){
            descuento = 0.08 * total;
        } else if (total > 50) {
            descuento = 0.10 * total;
        }
        totalDescuento = total - descuento;
        
        System.out.println("\nTotal de la compra sin descuento: $" + total);
        System.out.println("Descuento que se aplica: " + descuento);
        System.out.println("Total a pagar: $" + totalDescuento);
    }
}
