import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Loja lojaCriada = null;
        Produto produtoCriado = null;

        while (true) {
            System.out.println("(1) criar uma loja");
            System.out.println("(2) criar um produto");
            System.out.println("(3) sair");
            int opc = sc.nextInt();
            sc.nextLine();

            if (opc == 1) {
                System.out.print("Nome da loja: ");
                String nome = sc.nextLine();
                System.out.print("Quantidade funcionarios: ");
                int qtd = sc.nextInt();
                sc.nextLine();
                System.out.print("Salario base (ou -1): ");
                double salario = sc.nextDouble();
                sc.nextLine();
                System.out.print("Rua: ");
                String rua = sc.nextLine();
                System.out.print("Cidade: ");
                String cidade = sc.nextLine();
                System.out.print("Estado: ");
                String estado = sc.nextLine();
                System.out.print("Pais: ");
                String pais = sc.nextLine();
                System.out.print("CEP: ");
                String cep = sc.nextLine();
                System.out.print("Numero: ");
                String numero = sc.nextLine();
                System.out.print("Complemento: ");
                String complemento = sc.nextLine();
                System.out.print("Dia fundacao: ");
                int dia = sc.nextInt();
                System.out.print("Mes fundacao: ");
                int mes = sc.nextInt();
                System.out.print("Ano fundacao: ");
                int ano = sc.nextInt();
                sc.nextLine();

                Endereco e = new Endereco(rua, cidade, estado, pais, cep, numero, complemento);
                Data d = new Data(dia, mes, ano);
                if (salario == -1) lojaCriada = new Loja(nome, qtd, e, d);
                else lojaCriada = new Loja(nome, qtd, salario, e, d);

                System.out.println("Loja criada.");
            } else if (opc == 2) {
                System.out.print("Nome do produto: ");
                String nome = sc.nextLine();
                System.out.print("Preco: ");
                double preco = sc.nextDouble();
                System.out.print("Dia validade: ");
                int dia = sc.nextInt();
                System.out.print("Mes validade: ");
                int mes = sc.nextInt();
                System.out.print("Ano validade: ");
                int ano = sc.nextInt();
                sc.nextLine();
                Data dv = new Data(dia, mes, ano);
                produtoCriado = new Produto(nome, preco, dv);
                System.out.println("Produto criado.");
            } else if (opc == 3) {
                break;
            } else {
                System.out.println("Opção inválida");
            }

            if (produtoCriado != null && lojaCriada != null) {
                Data comparacao = new Data(20, 10, 2023);
                if (produtoCriado.estaVencido(comparacao)) System.out.println("PRODUTO VENCIDO");
                else System.out.println("PRODUTO NÃO VENCIDO");
                System.out.println(lojaCriada.toString());
            }
        }
        sc.close();
    }
}
