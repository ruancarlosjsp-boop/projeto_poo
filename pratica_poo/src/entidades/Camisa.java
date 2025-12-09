package entidades ;

public class Camisa {


    private String cor;
    private String tamanho;
    private Double preco;

    public Camisa(String cor, String tamanho, Double preco) {
        this.cor = cor;
        this.tamanho = tamanho;
        this.preco = preco;
    }

    public String getcor() {
        return cor;
    }

    public void setcor(String cor) {
        this.cor = cor;
    }

    public String gettamanho() {
        return tamanho;
    }

    public void settamanho(String tamanho) {
        this.tamanho = tamanho;

    }

    public Double getpreco() {
        return preco;
    }

    public void setpreco(Double preco) {
        this.preco = preco;
    }

    public void exibirDetalhes() {
        System.out.println("cor: " + cor);
        System.out.println("tamanho: " + tamanho);
        System.out.println("preco: R$" + preco);
    }

    public double calcularDesconto() {
        return preco * 0.90;
    }}