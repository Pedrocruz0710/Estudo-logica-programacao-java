import java.util.Scanner;

public class Entradasaidadedadosjava {
    public static void main(String[] args) {



//        System.out.println("Ola eu estudo java e essa e uma saida de dados com pular linha");
//        System.out.printf("Ola eu estudo java e essa e uma saida de dados que formata mas nao pula linha    ");
//        System.out.print("Ola eu estudo java e essa e uma saida de dados que nao pula linha");


        Scanner scanner = new Scanner(System.in);

        System.out.println("Olá digite o seu nome: ");
        String nome = scanner.nextLine();
        System.out.println("Nome: " + nome);

        System.out.println("Digite sua idade: ");
        int idade = scanner.nextInt();
        System.out.println(idade);

    }

}
