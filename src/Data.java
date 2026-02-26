public class Data {
    private int dia;
    private int mes;
    private int ano;

    public Data(int dia, int mes, int ano) {
        if (!dataValida(dia, mes, ano)) {
            System.out.println("Data inválida. Definindo data padrão 1/1/2000.");
            this.dia = 1;
            this.mes = 1;
            this.ano = 2000;
        } else {
            this.dia = dia;
            this.mes = mes;
            this.ano = ano;
        }
    }

    private boolean dataValida(int d, int m, int a) {
        if (a < 1) return false;
        if (m < 1 || m > 12) return false;
        int maxDia;
        switch (m) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                maxDia = 31; break;
            case 4: case 6: case 9: case 11:
                maxDia = 30; break;
            case 2:
                maxDia = (ehBissexto(a) ? 29 : 28); break;
            default:
                return false;
        }
        return d >= 1 && d <= maxDia;
    }

    public boolean verificaAnoBissexto() {
        return ehBissexto(this.ano);
    }

    private boolean ehBissexto(int a) {
        if (a % 400 == 0) return true;
        if (a % 100 == 0) return false;
        return a % 4 == 0;
    }

    public int getDia() { return dia; }
    public void setDia(int dia) { if (dataValida(dia, this.mes, this.ano)) this.dia = dia; else System.out.println("Data inválida ao setDia."); }
    public int getMes() { return mes; }
    public void setMes(int mes) { if (dataValida(this.dia, mes, this.ano)) this.mes = mes; else System.out.println("Data inválida ao setMes."); }
    public int getAno() { return ano; }
    public void setAno(int ano) { if (dataValida(this.dia, this.mes, ano)) this.ano = ano; else System.out.println("Data inválida ao setAno."); }

    @Override
    public String toString() {
        return dia + "/" + mes + "/" + ano;
    }
}
