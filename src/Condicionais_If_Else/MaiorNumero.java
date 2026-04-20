package Condicionais_If_Else;
import java.util.Scanner;
public class MaiorNumero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
         
        System.out.print("Digite o primeiro numero: ");
        int numero1 = scanner.nextInt();

        System.out.print("Digite o segundo numero: ");
        int numero2 = scanner.nextInt();

        if (numero1 > numero2) {
            System.out.println("O primeiro numero é maior");
        }else if (numero1 == numero2) {
            System.out.println("Numeros iguais!");
        }else{
            System.out.println("O segundo numero é maior.");
        }
    }
}
