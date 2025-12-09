package entidades ;

public class CamisaEstampada extends Camisa {


    private String estampa;

    public CamisaEstampada(String cor, String tamanho, Double preco, String estampa) {
        super(cor, tamanho, preco);
        this.estampa = estampa;
    }


    public String getEstampa() {
        return estampa;
    }

    public void setEstampa(String estampa) {
        this.estampa = estampa;
    }

    public void exibirDetalhes() {
        super.exibirDetalhes();
        System.out.println("Estampa: " + estampa);
    }


    public double calcularDesconto() {
        return this.preco * 0.95;
    }
}
