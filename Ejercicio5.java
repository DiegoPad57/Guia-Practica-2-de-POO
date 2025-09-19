public class Ejercicio5 
{
    public static void main(String[] args) 
    {
        int filas = 7, columnas = 5;

        for (int i = 1; i <= filas; i++) 
        {
            for (int j = 1; j <= columnas; j++) {
                if (i == 1 || i == 4 || i == filas || j == 1) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        
        System.out.println("\n");
        
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) 
            {
                if ( (i == 0) || (i == filas - 1) || (j == 0 && i > 0 && i < filas / 2) || (j == columnas - 1 && i > filas / 2 && i < filas - 1) || (i == filas / 2) ) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }   
    }   
}