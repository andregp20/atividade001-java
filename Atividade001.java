public class Atividade001 {

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Use: java Atividade001 \"seu texto aqui\"");
            return;
        }

        String texto = String.join(" ", args);
        texto = texto.replaceAll("[^a-zA-Z ]", "");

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
                if ("aeiou".indexOf(c) != -1) {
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
    }
}