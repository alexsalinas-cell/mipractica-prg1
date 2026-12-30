import java.util.Scanner;
public class Calculadora {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);
        System.out.println("¿Qué operación vas a realizar?");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicación");
        System.out.println("4. División");
        System.out.println("5. Raíz");
        System.out.println("6. Potencia");

        int operacion = teclado.nextInt();
        if (operacion == 5){
            System.out.println("Introduce el número:");
            double numero = teclado.nextDouble();
            System.out.println("introduce el indice de la (2 = cuadrada, 3 = cubica...):");
            double indice = teclado.nextDouble();
            if (numero <0) {
                System.out.println("no existe la raix de un numero negativo ");

            }else if(indice == 0){
                System.out.println("el indice no puede ser 0");
            
            }else if(indice == 2){
                System.out.println("El resultado es: " + Math.sqrt(numero));

            }else{
                System.out.println("El resultado es: " + Math.pow(numero, 1.0/ indice));
            }
        }else if (operacion >=1 && operacion <= 6){
            System.out.println("Introduce el primer numero:");
            double numeroUno = teclado.nextDouble();
            System.out.println(("Introduce el segundo numero. "));
            double numeroDos = teclado.nextDouble();
            switch (operacion) {
                case 1:
                    System.out.println("El resultado es: " + (numeroUno + numeroDos));
                    break;
                case 2:
                    System.out.println("El resultado es: " + (numeroUno - numeroDos));
                    break;
                case 3:
                    System.out.println("El resultado es: " + (numeroUno * numeroDos));
                    break;
                case 4:
                    if (numeroDos == 0) {
                        System.out.println("No se puede dividir entre 0");
                    } else {
                        System.out.println("El resultado es: " + (numeroUno / numeroDos));
                    }
                    break;
                case 6:
                    System.out.println("El resultado es: " + Math.pow(numeroUno, numeroDos));
                    break;
            }
        } else {
            System.out.println("Operación no válida");
        }
        
        teclado.close();

    }
}
