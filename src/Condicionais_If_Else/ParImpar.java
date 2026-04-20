package Condicionais_If_Else;
import java.util.Scanner;
public class ParImpar {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um numero: ");
        int numero = scanner.nextInt();
        if (numero %2 == 0) {
            System.out.println("O numero é par!");
        }else{
            System.out.println("O numero e impar!");
        }
    }
}
