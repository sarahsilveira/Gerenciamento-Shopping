public class Loja {
    private String nome;
    private int quantidadeFuncionarios;
    private double salarioBaseFuncionario;
    private Endereco endereco;
    private Data dataFundacao;
    private Produto[] estoqueProdutos;

   
    public Loja(String nome, int quantidadeFuncionarios) {
        this.nome = nome;
        this.quantidadeFuncionarios = quantidadeFuncionarios;
        this.salarioBaseFuncionario = -1;
        this.estoqueProdutos = new Produto[0];
    }

    public Loja(String nome, int quantidadeFuncionarios, double salarioBaseFuncionario) {
        this.nome = nome;
        this.quantidadeFuncionarios = quantidadeFuncionarios;
        this.salarioBaseFuncionario = salarioBaseFuncionario;
        this.estoqueProdutos = new Produto[0];
    }

    public Loja(String nome, int quantidadeFuncionarios, Endereco endereco, Data dataFundacao) {
        this.nome = nome;
        this.quantidadeFuncionarios = quantidadeFuncionarios;
        this.salarioBaseFuncionario = -1;
        this.endereco = endereco;
        this.dataFundacao = dataFundacao;
        this.estoqueProdutos = new Produto[0];
    }

    public Loja(String nome, int quantidadeFuncionarios, double salarioBaseFuncionario, Endereco endereco, Data dataFundacao) {
        this.nome = nome;
        this.quantidadeFuncionarios = quantidadeFuncionarios;
        this.salarioBaseFuncionario = salarioBaseFuncionario;
        this.endereco = endereco;
        this.dataFundacao = dataFundacao;
        this.estoqueProdutos = new Produto[0];
    }

    public Loja(String nome, int quantidadeFuncionarios, int quantidadeMaximaProdutos) {
        this.nome = nome;
        this.quantidadeFuncionarios = quantidadeFuncionarios;
        this.salarioBaseFuncionario = -1;
        this.estoqueProdutos = new Produto[Math.max(0, quantidadeMaximaProdutos)];
    }

    public Loja(String nome, int quantidadeFuncionarios, double salarioBaseFuncionario, int quantidadeMaximaProdutos) {
        this.nome = nome;
        this.quantidadeFuncionarios = quantidadeFuncionarios;
        this.salarioBaseFuncionario = salarioBaseFuncionario;
        this.estoqueProdutos = new Produto[Math.max(0, quantidadeMaximaProdutos)];
    }

    public Loja(String nome, int quantidadeFuncionarios, Endereco endereco, Data dataFundacao, int quantidadeMaximaProdutos) {
        this.nome = nome;
        this.quantidadeFuncionarios = quantidadeFuncionarios;
        this.salarioBaseFuncionario = -1;
        this.endereco = endereco;
        this.dataFundacao = dataFundacao;
        this.estoqueProdutos = new Produto[Math.max(0, quantidadeMaximaProdutos)];
    }

    public Loja(String nome, int quantidadeFuncionarios, double salarioBaseFuncionario, Endereco endereco, Data dataFundacao, int quantidadeMaximaProdutos) {
        this.nome = nome;
        this.quantidadeFuncionarios = quantidadeFuncionarios;
        this.salarioBaseFuncionario = salarioBaseFuncionario;
        this.endereco = endereco;
        this.dataFundacao = dataFundacao;
        this.estoqueProdutos = new Produto[Math.max(0, quantidadeMaximaProdutos)];
    }

    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public int getQuantidadeFuncionarios() { return quantidadeFuncionarios; }
    public void setQuantidadeFuncionarios(int quantidadeFuncionarios) { this.quantidadeFuncionarios = quantidadeFuncionarios; }
    public double getSalarioBaseFuncionario() { return salarioBaseFuncionario; }
    public void setSalarioBaseFuncionario(double salarioBaseFuncionario) { this.salarioBaseFuncionario = salarioBaseFuncionario; }

    public Endereco getEndereco() { return endereco; }
    public void setEndereco(Endereco endereco) { this.endereco = endereco; }
    public Data getDataFundacao() { return dataFundacao; }
    public void setDataFundacao(Data dataFundacao) { this.dataFundacao = dataFundacao; }

    public Produto[] getEstoqueProdutos() { return estoqueProdutos; }
    public void setEstoqueProdutos(Produto[] estoqueProdutos) { this.estoqueProdutos = estoqueProdutos; }

    public double gastosComSalario() {
        if (this.salarioBaseFuncionario == -1) return -1;
        return this.salarioBaseFuncionario * this.quantidadeFuncionarios;
    }

    public char tamanhoDaLoja() {
        if (this.quantidadeFuncionarios < 10) return 'P';
        if (this.quantidadeFuncionarios <= 30) return 'M';
        return 'G';
    }

    @Override
    public String toString() {
        String s = "Loja: " + nome + " | Funcionários: " + quantidadeFuncionarios + " | Salário base: " + salarioBaseFuncionario;
        if (endereco != null) s += " | Endereco: " + endereco.toString();
        if (dataFundacao != null) s += " | Fundacao: " + dataFundacao.toString();
        s += " | Capacidade estoque: " + (estoqueProdutos != null ? estoqueProdutos.length : 0);
        return s;
    }

    // Etapa 4 methods
    public void imprimeProdutos() {
        if (estoqueProdutos == null || estoqueProdutos.length == 0) {
            System.out.println("Nenhum produto no estoque.");
            return;
        }
        boolean any = false;
        for (int i = 0; i < estoqueProdutos.length; i++) {
            Produto p = estoqueProdutos[i];
            if (p != null) {
                System.out.println("Posição " + i + ": " + p.toString());
                any = true;
            }
        }
        if (!any) System.out.println("Nenhum produto no estoque.");
    }

    public boolean insereProduto(Produto p) {
        if (estoqueProdutos == null) return false;
        for (int i = 0; i < estoqueProdutos.length; i++) {
            if (estoqueProdutos[i] == null) {
                estoqueProdutos[i] = p;
                return true;
            }
        }
        return false; // sem espaço
    }

    public boolean removeProduto(String nomeProduto) {
        if (estoqueProdutos == null) return false;
        for (int i = 0; i < estoqueProdutos.length; i++) {
            if (estoqueProdutos[i] != null && estoqueProdutos[i].getNome().equals(nomeProduto)) {
                estoqueProdutos[i] = null;
                return true;
            }
        }
        return false;
    }
}
