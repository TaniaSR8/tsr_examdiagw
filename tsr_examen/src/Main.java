import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Examen Diágnostico");

        int numero = 0;
        int suma = 0;
        Scanner sc = new Scanner(System.in);
       // int[] numeros = new int[0];

        do{
            System.out.println("Ingresa un numero:");
            numero = sc.nextInt();
            //System.out.println(numero);
            if(numero==0){
                System.out.println(" Debes de ingresar un numeros que no sea 0 Saliendo");
            }else{
                System.out.println("Los numeros son" + numero);
                suma+=numero;
            }

        }while(numero>0);

            System.out.println("La suma de los numeros es:" + suma);
    }
}