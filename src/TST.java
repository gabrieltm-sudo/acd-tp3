import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class TST {
    private static final Locale PT_BR = Locale.forLanguageTag("pt-BR");
    private TSTNode raiz = null;
    private int totalPalavras = 0;

    public void inserir(String palavra) {
        if (palavra == null) 
            return;
        String limpa = normalizar(palavra);
        if (limpa.isEmpty()) 
            return;

        raiz = inserir(raiz, limpa, 0);
    }

    private TSTNode inserir(TSTNode no, String palavra, int indice) {
        char c = palavra.charAt(indice);

        if (no == null) {
            no = new TSTNode(c);
        }

        if (c < no.getCaractere()) {
            no.setEsquerda(inserir(no.getEsquerda(), palavra, indice));
        } else if (c > no.getCaractere()) {
            no.setDireita(inserir(no.getDireita(), palavra, indice));
        } else {
            if (indice + 1 < palavra.length()) {
                no.setMeio(inserir(no.getMeio(), palavra, indice + 1));
            } else {
                if (!no.isFimDePalavra()) {
                    no.setFimDePalavra(true);
                    totalPalavras++;
                }
            }
        }
        return no;
    }

    public boolean contem(String palavra) {
        if (palavra == null) 
            return false;
        String limpa = normalizar(palavra);
        if (limpa.isEmpty()) 
            return false;

        TSTNode no = buscarNo(raiz, limpa, 0);
        if(no != null && no.isFimDePalavra()) {
            return true;
        }
        return false;
    }

    private TSTNode buscarNo(TSTNode no, String palavra, int indice) {
        if (no == null) 
            return null;

        char c = palavra.charAt(indice);

        if (c < no.getCaractere()) {
            return buscarNo(no.getEsquerda(), palavra, indice);
        } else if (c > no.getCaractere()) {
            return buscarNo(no.getDireita(), palavra, indice);
        } else {
            if (indice + 1 == palavra.length()) {
                return no;
            }
            return buscarNo(no.getMeio(), palavra, indice + 1);
        }
    }

    public List<String> sugerir(String prefixo, int limite) {
        List<String> sugestoes = new ArrayList<>();
        if (prefixo == null || limite <= 0) return sugestoes;

        String limpo = normalizar(prefixo);
        if (limpo.isEmpty()) {
            coletarPalavras(raiz, new StringBuilder(), sugestoes, limite);
            return sugestoes;
        }

        TSTNode noPrefixo = buscarNo(raiz, limpo, 0);
        if (noPrefixo == null) {
            return sugestoes;
        }

        if (noPrefixo.isFimDePalavra()) {
            sugestoes.add(limpo);
        }

        coletarPalavras(noPrefixo.getMeio(), new StringBuilder(limpo), sugestoes, limite);
        return sugestoes;
    }

    private void coletarPalavras(TSTNode no, StringBuilder atual, List<String> resultados, int limite) {
        if (no == null || resultados.size() >= limite) {
            return;
        }
        coletarPalavras(no.getEsquerda(), atual, resultados, limite);

        if (resultados.size() >= limite) 
            return;

        atual.append(no.getCaractere());
        if (no.isFimDePalavra()) {
            resultados.add(atual.toString());
        }

        coletarPalavras(no.getMeio(), atual, resultados, limite);
        atual.deleteCharAt(atual.length() - 1);

        coletarPalavras(no.getDireita(), atual, resultados, limite);
    }

    private String normalizar(String texto) {
        return texto.trim().toLowerCase(PT_BR);
    }

    public int getTotalPalavras() {
        return totalPalavras;
    }
}