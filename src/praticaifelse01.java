import java.util.Scanner;

public class praticaifelse01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um numero");
        int numero = scanner.nextInt();

        if (numero > 0) {
            System.out.println("Número positivo");
        }else if (numero == 0 ) {
            System.out.println("Número zero");

        } else {
            System.out.println("Número negativo");
        }

        System.out.println("Digite outro numero:");
        int numeroDois = scanner.nextInt();

        if (numeroDois % 2 ==0){
            System.out.println("Par");
        }else{
            System.out.println("Impar");
        }

        System.out.println("Digite a nota de Matematica: ");
        double notaUm = scanner.nextDouble();
        System.out.println("Digite a nota de Portugues:");
        double notaDois = scanner.nextDouble();
        System.out.println("Digite a nota de História");
        double notaTres = scanner.nextDouble();

        double media =(notaUm + notaDois + notaTres) / 3 ;

        if (media >= 7){
            System.out.println("Aprovado");
        } else if (media >= 5){
            System.out.println("Recuperação");
        } else {
            System.out.println("Reprovado");
        }


        System.out.println("Sua media foi de: " + media);


        System.out.println("Digite sua idade");
        int idade = scanner.nextInt();

        if (idade <= 12){
            System.out.println("Criança");
        } else if (idade <= 17) {
            System.out.println("Adolescente");

        } else if(idade <= 59){
            System.out.println("Adulto");
        } else {
            System.out.println("idoso");
        }

        System.out.println("Digite 3 numeros para verificar");
        int num = scanner.nextInt();
        int ndois = scanner.nextInt();
        int ntres = scanner.nextInt();

        if (num > ndois && num > ntres){
            System.out.println("o Primeiro numero foi o maior");
        } else if(ndois>num && ndois > ntres){
            System.out.println("O segundo numero foi o maior");
        } else {
            System.out.println("o terceito numero é o maior");
        }

        System.out.println("Digite o ano");
        int ano = scanner.nextInt();

        if(ano % 4 == 0 && ano % 100 != 0 || ano % 400 == 0){
            System.out.println("Ano bissexto");
        }else {
            System.out.println("ano comum");
        }

    }
}
