public class TrabalhandoComStrings {
    public static void main(String[] args) {

        String nome = "Pedro";
        String nomeDois = "Ana";
        String nomeEmMaiusculo = nome.toUpperCase();
        String sobrenome = " Cruz";
        String nomeCompleto = nome.concat(sobrenome);
        int idade = 20;
        int tamanhoString = nome.length();
        boolean nomeIgual = nome.equals(nomeDois);

        System.out.println("Prazer, " + nome + " tenho " + idade + " anos!");
        System.out.println(tamanhoString);
        System.out.println(nomeEmMaiusculo);
        System.out.println(nomeIgual);
        System.out.println(nomeCompleto);
    }
}
