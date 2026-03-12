import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Pessoa p = new Pessoa();

        System.out.print("Digite o nome: ");
        p.nome = scanner.nextLine();

        System.out.print("Digite a idade: ");
        p.idade = scanner.nextInt();

        System.out.println("\n--- Objeto Instanciado ---");
        p.exibirDados();

        scanner.close();
    }
}