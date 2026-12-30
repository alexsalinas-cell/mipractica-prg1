import java.util.Scanner;
public class Calculadora {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);
        System.out.println("introduce un numero:");
        int numeroUno = teclado.nextInt();
        System.out.println("ahora otro numero:");
        int numeroDos = teclado.nextInt();


        System.out.println("¿que opercion vas a realizar? " + " 1. suma " + " 2.resta " + " 3.multiplicacion " + " 4. division " + " 5.raiz cuadrada " + " 6. potencia");
        int operacion = teclado.nextInt();
        
        if (operacion == 1){
            System.out.println("el resultado es: " + (numeroUno + numeroDos));
        }
        if (operacion == 2){
            System.out.println("el resultado es: " + (numeroUno - numeroDos));
        }
        if (operacion == 3){
            System.out.println("el resultado es:" + (numeroUno * numeroDos));
        }
        if (operacion == 4){
            System.out.println("el resultado es: " + (numeroUno / numeroDos));
        }
        if (operacion == 5 ){
            System.out.println("el resultado del primer numero: " + Math.sqrt(numeroUno));
            System.out.println("el resultado del segundo numero: " + Math.sqrt(numeroDos));
        }
        if (operacion ==6){
            System.out.println("el resultado es:" + Math.pow(numeroUno, 2));
            System.out.println("el resultado del segundo numero es: " + Math.pow(numeroDos, 2));

            teclado.close();
        }
        
        }
    }
        
        
