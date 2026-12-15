public class Estruturaifelse {
    public static void main(String[] args) {

//        Scanner scanner = new Scanner(System.in);
//
//        System.out.println("Digite sua idade abaixo: ");
//        int idade = scanner.nextInt();
//
//
//        if (idade >= 18){
//            System.out.println("Você é maior de idade! ");
//        }
//        else {
//            System.out.println("Você é menor de idade!");
//        }

//        boolean estaChovendo = true;
//
//        if (!estaChovendo){
//            System.out.println("Vamos sair");
//        } else{
//            System.out.println("Vamos ficar em casa");
//        }

        boolean temDinheiro = false;
        boolean temCartao = false;

        if (temDinheiro && temCartao){
            System.out.println("Pede um ze e um ifood");

        } else if(temCartao || temDinheiro){
            System.out.println("Pede so um ifood");

        } else{
            System.out.println("vamos cozinhar");
        }

    }
}
