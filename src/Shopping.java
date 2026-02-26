public class Shopping {
    private String nome;
    private Endereco endereco;
    private Loja[] lojas;

    public Shopping(String nome, Endereco endereco, int capacidadeMaximaLojas) {
        this.nome = nome;
        this.endereco = endereco;
        this.lojas = new Loja[Math.max(0, capacidadeMaximaLojas)];
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Endereco getEndereco() { return endereco; }
    public void setEndereco(Endereco endereco) { this.endereco = endereco; }
    public Loja[] getLojas() { return lojas; }
    public void setLojas(Loja[] lojas) { this.lojas = lojas; }

    @Override
    public String toString() {
        String s = "Shopping: " + nome + " | Endereco: " + (endereco != null ? endereco.toString() : "null") + " | Capacidade lojas: " + (lojas != null ? lojas.length : 0);
        return s;
    }
    public boolean insereLoja(Loja loja) {
     for (int i = 0; i < lojas.length; i++) {
        if (lojas[i] == null) {
            lojas[i] = loja;
            return true;
        }
    }
    return false;
}

    public boolean removeLoja(String nomeLoja) {
        if (lojas == null) return false;
        for (int i = 0; i < lojas.length; i++) {
            if (lojas[i] != null && lojas[i].getNome().equals(nomeLoja)) {
                lojas[i] = null;
                return true;
            }
        }
        return false;
    }

   public int quantidadeLojasPorTipo(String tipoLoja) {
    if (tipoLoja == null || lojas == null) return 0;

    int contador = 0;
    String tipoNormalizado = tipoLoja.toLowerCase()
        .replace("á", "a")
        .replace("ã", "a")
        .replace("â", "a")
        .replace("é", "e")
        .replace("í", "i")
        .replace("ó", "o")
        .replace("ô", "o")
        .replace("ç", "c");

    for (Loja loja : lojas) {
        if (loja != null) {
            if (tipoNormalizado.equals("alimentacao") && loja instanceof Alimentacao) contador++;
            else if (tipoNormalizado.equals("bijuteria") && loja instanceof Bijuteria) contador++;
            else if (tipoNormalizado.equals("informatica") && loja instanceof Informatica) contador++;
            else if (tipoNormalizado.equals("vestuario") && loja instanceof Vestuario) contador++;
            else if (tipoNormalizado.equals("cosmetico") && loja instanceof Cosmetico) contador++;
        }
    }

    return contador;
}



    public Informatica lojaSeguroMaisCaro() {
        if (lojas == null) return null;
        Informatica melhor = null;
        double maior = Double.NEGATIVE_INFINITY;
        for (Loja l : lojas) {
            if (l != null && l instanceof Informatica) {
                Informatica inf = (Informatica) l;
                if (inf.getSeguroEletronicos() > maior) {
                    maior = inf.getSeguroEletronicos();
                    melhor = inf;
                }
            }
        }
        return melhor;
    }
}
