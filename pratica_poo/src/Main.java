import entidades.Camisa;
import entidades.CamisaEstampada;

public class Main {
    public static void main(String[] args) {

        Camisa simples = new Camisa();
        CamisaEstampada estampada = new CamisaEstampada();
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("=== Camisas simples ===");
        simples.exibirDetalhes();
        System.out.println("Preço com desconto: R$" + simples.calcularDesconto());
        {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("\n=== Camisa Estampada ===");
            estampada.exibirDetalhes();
            System.out.println("Preço com desconto: R$" + estampada.calcularDesconto());
        }
    }
}
