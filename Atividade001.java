import java.util.Scanner;

public class Atividade001 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o texto: ");
        String texto = scanner.nextLine();

        texto = texto.replaceAll("[^a-zA-ZÀ-ÿ ]", "");

        String[] palavras = texto.trim().split("\\s+");

        int totalPalavras = 0;
        int totalVogais = 0;
        int palavrasPar = 0;
        int palavrasImpar = 0;

        for (String palavra : palavras) {
            if (palavra.isEmpty()) continue;

            totalPalavras++;
            int tamanho = palavra.length();

            for (char c : palavra.toLowerCase().toCharArray()) {
                if ("aeiouáéíóúâêîôûãõàèìòùäëïöü".indexOf(c) != -1) {
                    totalVogais++;
                }
            }

            if (tamanho % 2 == 0) palavrasPar++;
            else palavrasImpar++;
        }

        System.out.println("Quantidade de palavras: " + totalPalavras);
        System.out.println("Quantidade de vogais: " + totalVogais);
        System.out.println("Palavras com letras PAR: " + palavrasPar);
        System.out.println("Palavras com letras ÍMPAR: " + palavrasImpar);

        scanner.close();
    }
}