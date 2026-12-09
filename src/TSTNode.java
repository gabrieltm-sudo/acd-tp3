public class TSTNode {
    private final char caractere;
    private boolean fimDePalavra = false;
    private TSTNode esquerda;
    private TSTNode meio;
    private TSTNode direita;

    public TSTNode(char caractere) {
        this.caractere = caractere;
    }

    public char getCaractere() {
        return caractere;
    }

    public boolean isFimDePalavra() {
        return fimDePalavra;
    }

    public void setFimDePalavra(boolean fimDePalavra) {
        this.fimDePalavra = fimDePalavra;
    }

    public TSTNode getEsquerda() {
        return esquerda;
    }

    public void setEsquerda(TSTNode esquerda) {
        this.esquerda = esquerda;
    }

    public TSTNode getMeio() {
        return meio;
    }

    public void setMeio(TSTNode meio) {
        this.meio = meio;
    }

    public TSTNode getDireita() {
        return direita;
    }

    public void setDireita(TSTNode direita) {
        this.direita = direita;
    }
}