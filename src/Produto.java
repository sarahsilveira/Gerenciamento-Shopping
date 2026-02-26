public class Produto {
    private String nome;
    private double preco;
    private Data dataValidade;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public Produto(String nome, double preco, Data dataValidade) {
        this.nome = nome;
        this.preco = preco;
        this.dataValidade = dataValidade;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }
    public Data getDataValidade() { return dataValidade; }
    public void setDataValidade(Data dataValidade) { this.dataValidade = dataValidade; }

    public boolean estaVencido(Data data) {
        if (this.dataValidade == null || data == null) return false;
        if (this.dataValidade.getAno() < data.getAno()) return true;
        if (this.dataValidade.getAno() > data.getAno()) return false;
        if (this.dataValidade.getMes() < data.getMes()) return true;
        if (this.dataValidade.getMes() > data.getMes()) return false;
        return this.dataValidade.getDia() < data.getDia();
    }

    @Override
    public String toString() {
        String s = "Produto: " + nome + " | Preco: " + preco;
        if (dataValidade != null) s += " | Validade: " + dataValidade.toString();
        return s;
    }
}
