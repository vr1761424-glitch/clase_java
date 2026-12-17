//Inporto la clase Scanner para poder leer la entrada del usuario
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
// Crear la variable Scanner para leer lo que entre en la terminal
        Scanner scanner = new Scanner(System.in);
// Es para imprimir el numero 
        System.out.print("Igrese el numero ");
// toca hacer definir la varible donde segudara la varible Scanner que hicimos
        double n1 = scanner.nextDouble();
// VAMOS HACER QUE GRESE EL SEGUNDO NUMERO
        System.out.print("Ingresar el 2 numero");
        double n2 = scanner.nextDouble();
// VAMAS A PEDIR AL USUARIO Q INGRESE LO QUE AE VA A REALIZAR ES DECIR CREAMOS UN MENU DE OPCIONES
        System.out.print("Ingresar la operacion que desea realizar");
        System.out.print("+");
        System.out.print("-");
        System.out.print("*");
        System.out.print("/");
//DEFINIR LA VARIABLE OPCION PARA QUE SE GUARDE LA OPCION DEL USUARIO
        char opcion = scanner.next().charAt(0);
// USAR SWICH PARA REALIZAR LA OPCION QUE EL USUARIO DESEA
        switch (opcion){
            case '+':
                System.out.print("El resultado de la suma es"+(n1+n2));
                break;
            case '-' :
                System.out.print("El resultado de la resta es"+(n1-n2));
                break;
            case '*':
                System.out.print("El resultado de la multiplicacion es"+(n1*n2));
                break;
            case '/' :
                System.out.print("El resultado de la divicion es"+(n1/n2));
                break;

        }     


        





      
        
    }
}