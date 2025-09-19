public class Ejercicio2 
{

    public static void main(String[] args) 
    {
        int suma, a = 0, b = 1, contPrimos = 0, contNoPrimos = 0;
                
        for (int i = 0; i < 15; i++) 
        {
            if (i <= 1)
            {
                suma = i;
            } else 
            {
            suma = a + b;
            a = b;
            b = suma;
            }
            System.out.print(suma + " ");
            
            boolean EsPrimo = true;
            if (suma <= 1)
            {
                EsPrimo = false;
            } else 
            {
                for (int j = 2; j <= suma / 2; j++)
                {
                    if (suma % j == 0)
                    {
                        EsPrimo = false;
                        
                    }
                }
            }
            
            if (EsPrimo){
                contPrimos++;
            } else 
            {
                contNoPrimos++;
            }
        }
        System.out.println("\nCantidad de primos: " + contPrimos);
        System.out.println("Cantidad de no primos: " + contNoPrimos);
    }  
}
