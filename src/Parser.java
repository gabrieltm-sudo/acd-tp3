import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Set;
import java.util.regex.Pattern;

public class Parser{
    private static final Locale LOCALE_PT_BR = Locale.forLanguageTag("pt-BR");
    private static final Pattern PALAVRA_VALIDA = Pattern.compile("^[a-záàâãéêíóôõúüç-]+$");

    // Carrega do arquivo todas as palavras, passando por uma normalização (tirando espaços e deixando em minúsculas).
    // Após isso, embaralha as palavras para adicionar na TST
    
    public static void carregarArq(Path caminhoArquivo, Trie trie) throws IOException{    
        Set<String> palavrasUnicas = new HashSet<>();

        try(BufferedReader leitor = Files.newBufferedReader(caminhoArquivo, StandardCharsets.UTF_8)){    
            String linha;
            while ((linha = leitor.readLine()) != null){
                String palavra = normalizacao(linha);

                if(!palavra.isEmpty() && PALAVRA_VALIDA.matcher(palavra).matches()){  // verifica se bate no regex feito (sem símbolos estranhos)
                    palavrasUnicas.add(palavra);
                }    
            }
        }

        List<String> palavras = new ArrayList<>(palavrasUnicas);
        Collections.shuffle(palavras, new Random(42)); // embaralha tudo
        
        for(String palavra : palavras){
            trie.inserir(palavra);
        }
    }

    public static String normalizacao(String texto){
        return texto.trim().toLowerCase(LOCALE_PT_BR);
    }
}
