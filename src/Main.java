import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Necessário o usuario digitar pra nós dois valores x
        //calcular os valores com base nas operações
        //mostrar na tela

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o primeiro valor:");
        int valorUm = scanner.nextInt();

        System.out.println("Digite o segundo valor");
        int valorDois = scanner.nextInt();

        System.out.println("A soma dos dois valores é " + (valorUm + valorDois));
        System.out.println("A subtração dos dois valores é " + (valorUm - valorDois));
        System.out.println("A multiplicação dos dois valores é " + (valorUm * valorDois));
        System.out.println("A divisão dos dois valores é " + (valorUm / valorDois));
    }
}