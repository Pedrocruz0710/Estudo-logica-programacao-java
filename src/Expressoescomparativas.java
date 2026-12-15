import java.util.Scanner;

public class Expressoescomparativas {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int maiorIdade = 18;

        System.out.println("Digite sua idade abaixo para verificarmos se voce tem acesso a isso: ");
        int idade = scanner.nextInt();

        System.out.println(idade >=maiorIdade);


    }

}
