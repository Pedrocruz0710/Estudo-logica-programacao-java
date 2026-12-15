public class Aulaoperadoresaritimeticos {
    public static void main(String[] args) {

        double pao = 10.50;
        double queijo = 23.50;
        double leite = 12.25;
        double desconto = 0.9;
        double valorDesconto = (1-desconto) *100;

        double valorTotal = pao + queijo + leite;
        double valorTotalComDesconto = valorTotal * desconto;
        System.out.println("valor total: R$" + valorTotal);
        System.out.println("Valor apos o desconto de " + valorDesconto +  "% R$" + valorTotalComDesconto);

    }

}
