import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final int LIMITE_SUGESTOES = 10;

    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        TST tst = new TST();

        System.out.print("Insira o nome ou caminho do arquivo com as palavras carregadas na TST: ");
        String nomeArq = scan.nextLine().trim();

        if(nomeArq.isEmpty()){
            nomeArq = "../samples_palavras/palavras.txt";
        }
        
        Path caminho = Path.of(nomeArq);        

        try{
            long inicio = System.currentTimeMillis();
            Parser.carregarArq(caminho, tst);
            long tempoMs = System.currentTimeMillis() - inicio;

            System.out.println("Dicionário carregado: " + tst.getTotalPalavras() + " palavras em " + tempoMs + " ms.");
        }catch (IOException e){
            System.err.println("[ ERRO ] Erro ao ler o arquivo de palavras: " + e.getMessage());
            return;
        }

        List<String> textoMontado = new ArrayList<>();

        while(true){
            System.out.println("\n===================================================\n");
            System.out.println("Texto atual: " + String.join(" ", textoMontado));
            System.out.print("Digite um prefixo ('/help' para comandos especiais): ");
            
            if(!scan.hasNextLine())
                break;
            String entrada = scan.nextLine().trim();

            if(entrada.equalsIgnoreCase("/q"))
                break;
            else if(entrada.equalsIgnoreCase("/d")){
                removePalavra(textoMontado);
                continue;
            }else if(entrada.equalsIgnoreCase("/l")){
                limparTexto(textoMontado);
                continue;
            }else if(entrada.equalsIgnoreCase("/help")){
                help();
                continue;
            }else if(entrada.startsWith("/")) {
                System.out.println("[ ERRO ] Comando desconhecido. Digite '/help' para ver os comandos.");
                continue;
            }
            
            if(entrada.isEmpty())
                continue;

            String prefixo = Parser.normalizacao(entrada);
            List<String> sugestoes = tst.sugerir(prefixo, LIMITE_SUGESTOES);

            if(sugestoes.isEmpty()) {
                System.out.println("Nenhuma sugestão encontrada. Adicionando '" + entrada + "'.");
                textoMontado.add(entrada);
                continue;
            }

            System.out.println("\n===================================================\n");
            System.out.println("Sugestões:");
            System.out.println("0. Manter \"" + entrada + "\"");

            for (int i = 0; i < sugestoes.size(); i++){
                System.out.printf("%d. %s%n", i + 1, sugestoes.get(i));
            }
            System.out.println("-1. Descartar palavra");

            int op = lerOp(scan, sugestoes.size());

            if(op==0){
                textoMontado.add(entrada);
            }else if(op==-1){
                System.out.println("Nenhuma sugestão selecionada.");
                continue;
            }
                else{
                String opEscolhida = aplicarCapitalizacao(entrada, sugestoes.get(op-1));
                textoMontado.add(opEscolhida);
            }
        }
        scan.close();
        
        System.out.println("\nTexto final:");
        System.out.println(String.join(" ", textoMontado));
    }

    private static int lerOp(Scanner scan, int maxOp){
        int op;
        do{
            System.out.print("\nSelecione uma das opções acima: ");

            if(scan.hasNextInt()){
                op = scan.nextInt();
                scan.nextLine(); // limpa buffeer
            }else{
                scan.nextLine();
                op = -2;
            }

            if(op!=-1 && (op<0 || op>maxOp)){
                System.out.println("Opção inválida! Por favor, selecione uma das opções disponíveis.");
            }

        }while(op!=-1 && (op<0 || op>maxOp));

        return op;
    }
    
    private static String aplicarCapitalizacao(String entradaOG, String sugestao){
        if(entradaOG.length()>1 && entradaOG.equals(entradaOG.toUpperCase())){
            return sugestao.toUpperCase();
        }
        
        if(Character.isUpperCase(entradaOG.charAt(0))) {
            return Character.toUpperCase(sugestao.charAt(0)) + sugestao.substring(1); // Primeira maiúscula
        }
        return sugestao;
    }

    private static void removePalavra(List<String> texto){
        if(!texto.isEmpty()){
            String removida = texto.remove(texto.size()-1);
            System.out.println("A palavra " + removida + " foi removida do texto com sucesso.");
        }else{
            System.out.println("[ ERRO ] O texto está vazio.");
        }
    }

    private static void limparTexto(List<String> texto){
        if(!texto.isEmpty()){
            texto.clear();
            System.out.println("Texto limpo com sucesso.");
        }else{
            System.out.println("[ ERRO ] O texto está vazio.");
        }
    }

    private static void help(){
        System.out.println("===================================================\n");
        System.out.println("Comandos disponíveis (todos começam com '/'): ");
        System.out.println("/q -> Encerrar programa;");
        System.out.println("/d -> Deletar última palavra adicionada no texto;");
        System.out.println("/l -> Limpar texto;");
        System.out.println("/help -> Visualizar comandos.");
    }
}