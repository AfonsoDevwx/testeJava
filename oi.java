import java.util.Scanner;
public class oi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite seu nome:");
        String nome = scanner.nextLine();
        System.out.println("Digite sua idade:");
        int idade = scanner.nextInt();
        System.out.println("Digite o seu salário mensal:");
        double salario = scanner.nextDouble();

        System.out.println("Olá " + nome + ". Sua iadade é: " + idade + ". E o seu salário mensal é de: " + salario + "R$.");
    }
}
