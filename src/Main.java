import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final int LIMITE_SUGESTOES = 5;

    public static void main(String[] args){
        Trie trie = new Trie();
        Path caminho = Path.of("samples_palavras", "palavras.txt");

        try{
            long inicio = System.currentTimeMillis();
            Parser.carregarArq(caminho, trie);
            long tempoMs = System.currentTimeMillis() - inicio;

            System.out.println("Dicionário carregado: " + trie.getTotalPalavras() + " palavras em " + tempoMs + " ms");
        }catch (IOException e){
            System.err.println("Erro ao ler o arquivo de palavras: " + e.getMessage());
            return;
        }

        List<String> textoMontado = new ArrayList<>();

        try (Scanner scan = new Scanner(System.in)){
            while(true){
                System.out.println("\n----------------------------------------");
                System.out.println("Texto atual: " + String.join(" ", textoMontado));
                System.out.print("Digite um prefixo (ou '/q' para encerrar): ");

                if(!scan.hasNextLine()) break;
                String entrada = scan.nextLine().trim();

                if(entrada.equals("/q"))
                    break;

                if(entrada.isEmpty())
                    continue;


                String prefixo = Parser.normalizacao(entrada);
                List<String> sugestoes = trie.sugerir(prefixo, LIMITE_SUGESTOES);

                if(sugestoes.isEmpty()) {
                    System.out.println("Nenhuma sugestão encontrada. Adicionando '" + entrada + "'.");
                    textoMontado.add(entrada);
                    continue;
                }

                System.out.println("Sugestões:");
                System.out.println("  0) Manter \"" + entrada + "\"");
                for (int i = 0; i < sugestoes.size(); i++){
                    System.out.printf("  %d) %s%n", i + 1, sugestoes.get(i));
                }

                int op = lerOp(scan, sugestoes.size());
                if(op==0){
                    textoMontado.add(entrada);
                }
                else{
                    String opEscolhida = aplicarCapitalizacao(entrada, sugestoes.get(op-1));
                    textoMontado.add(opEscolhida);
                }
            }
        }

        System.out.println("\nTexto final:");
        System.out.println(String.join(" ", textoMontado));
    }

    private static int lerOp(Scanner scan, int maxOp){
        int op;
        do{
            System.out.println("Escolha uma opção (0-" + maxOp +"): ");

            if(scan.hasNextInt()){
                op = scan.nextInt();
                scan.nextLine(); // limpa buffeer
            } 
            else{
                scan.nextLine();
                op = -1;
            }

            if(op<0 || op>maxOp){
                System.out.println("Opção inválida! Por favor, selecione uma das opções disponíveis.");
            }

        }while(op<0 || op>maxOp);

        return op;
    }
    
    private static String aplicarCapitalizacao(String entradaOG, String sugestao){
        if(entradaOG.length()>1 && entradaOG.equals(entradaOG.toUpperCase())){
            return sugestao.toUpperCase();
        }
        
        if(Character.isUpperCase(entradaOG.charAt(0))) {
            return Character.toUpperCase(sugestao.charAt(0)) + sugestao.substring(1); // Primeira Maiúscula
        }
        return sugestao;
    }
}