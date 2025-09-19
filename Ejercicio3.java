import java.util.Scanner;

public class Ejercicio3 
{
    public static void main(String[] args) 
    {
        Scanner leer = new Scanner (System.in);
        
        int num, mayor, menor;
        
        System.out.println("\n***Encontrar numero mayor y menor de 6 numeros ingresados***\n");
        System.out.print("Ingrese un numero: ");
        num = leer.nextInt();
        mayor = num;
        menor = num;
        
        for(int i = 2; i <= 6; i++)
        {
            System.out.print("Ingrese un numero: ");
            num = leer.nextInt();
            
            mayor = Math.max(mayor, num);
            menor = Math.min(menor, num);
        }
        
        System.out.println("\nEl numero mayor es: " +  mayor);
        System.out.println("El numero menor es: " + menor);
    }
    
}
