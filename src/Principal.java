
import javax.swing.JOptionPane;

public class Principal {

    //vetores para armazenar os dados dos produtos
    static int MAX = 100;
    static String[] nomes = new String[MAX];
    static double[] precos = new double[MAX];
    static String[] unidades = new String[MAX];
    static int[] quantidades = new int[MAX];
    static int totalProdutos = 0;
    
    //menu principal do sistema.
    public static int menuPrincipal() {
        int opcao = Integer.parseInt(JOptionPane.showInputDialog(
                "VAULTSTOCK COMERCIO DE PRODUTOS DE PAPELARIA LTDA.\n"
                + "SISTEMA DE CONTROLE DE ESTOQUE\n\n"
                + "MENU PRINCIPAL\n\n"
                + "1 - CADASTRO DE PRODUTOS\n"
                + "2 - MOVIMENTAÇÃO\n"
                + "3 - REAJUSTE DE PREÇOS\n"
                + "4 - RELATÓRIOS\n"
                + "0 - FINALIZAR\n\n"
                + "OPÇÃO: "
        ));
        return opcao;
    }

    public static void main(String[] args) {
        int opcao = -1;

        do {
            opcao = menuPrincipal();

            switch (opcao) {
                case 1:
                    Cadastro.menuCadastro();
                    break;
                case 2:
                    Movimentacao.menuMovimentacao();
                    break;
                case 3:
                    Reajuste.menuReajuste();
                    break;
                case 4:
                    Relatorio.menuRelatorio();
                    break;
                case 0:
                    JOptionPane.showMessageDialog(null, "Encerrando o sistema. Até logo!");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida!");
                    break;
            }
        } while (opcao != 0);
    }
}
