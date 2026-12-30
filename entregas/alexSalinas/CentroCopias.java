import java.util.Scanner; // llamo a la libreria Scanner para leer datos


public class CentroCopias { // declaro la clase CentroCopias
    public static void main(String[] args){   // declaro el metodo main
        Scanner teclado = new Scanner(System.in);   // creo un objeto de la clase Scanner llamado teclado
        System.out.println("Ingrese el número de copias:");    // pido al usuario que ingrese un numero de copias
        int paginas = teclado.nextInt();     // declaro la variable paginas y  le asigno el valor que yo quiera

        int totalCentavos;   // declaro la variable totalCentavos que almacenara el costo total en centavos

        if(paginas <= 20){        // si el numero de paginas es mayor o igual a 20 cobra 10 centavos     
            totalCentavos = paginas * 10;     // el total de centavos es igual a paginas x centavos

        } else {               // si las paginas son mayores a 20 
            int paginasAdicionales = paginas - 20;   //paginas adicionales es igaul a paginas -20
            totalCentavos = 200 + paginasAdicionales * 6;  // el total de centavos ahora sera los centavos en de las pgainas anteriores + los centavos de las adicionales
        }
        System.out.println("El costo total es: " + totalCentavos + " centavos");  // imprimir el costo total
        teclado.close(); //liberar recursos del objeto Scanner

    }

}
