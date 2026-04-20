package Condicionais_If_Else;
import java.util.Scanner;
public class ClassificarIdade {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite uam idade: ");
        int idade = scanner.nextInt();
        if (idade <= 12) {
            System.out.println("Criança");
        }else if (idade <= 17) {
            System.out.println("Adolescente");
        }else{
            System.out.println("Adulto");
        }
    }
}
