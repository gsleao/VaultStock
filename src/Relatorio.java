
import javax.swing.JOptionPane;

public class Relatorio {

    public static void menuRelatorio() {
        int opcao = -1;
        do {
            opcao = Integer.parseInt(JOptionPane.showInputDialog("XYZ COMERCIO DE PRODUTOS LTDA. \n" + "SISTEMA DE CONTROLE DE ESTOQUE\n\n"
                    + "RELATORIOS\n\n"
                    + "1 - LISTA DE PREÇO\n"
                    + "2 - BALANÇO FÍSICO-FINANCEIRO\n"
                    + "0 - RETORNAR\n\n"
                    + "OPÇÃO :"
            ));
            switch (opcao) {
                case 1:
                    listaPrecos();
                    break;
                case 2:
                    balanco();
                    break;
                case 0:
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "opção inválida!");
                    break;
            }
        } while (opcao != 0);
    }

    public static void listaPrecos() {
        if (Principal.totalProdutos == 0) {

            JOptionPane.showMessageDialog(null, "Nenhum produto cadastrado!");
            return;
        }
        //ordena por nome alfabeticamente
        for (int i = 0; i < Principal.totalProdutos - 1; i++) {
            for (int j = i + 1; j < Principal.totalProdutos; j++) {
                if (Principal.nomes[i].compareToIgnoreCase(Principal.nomes[j]) > 0) {
                    //troca nomes
                    String auxNome = Principal.nomes[i];
                    Principal.nomes[i] = Principal.nomes[j];
                    Principal.nomes[j] = auxNome;
                    //troca precos
                    double auxPreco = Principal.precos[i];
                    Principal.precos[i] = Principal.precos[j];
                    Principal.precos[j] = auxPreco;
                    //troca unidades
                    String auxUnidade = Principal.unidades[i];
                    Principal.unidades[i] = Principal.unidades[j];
                    Principal.unidades[j] = auxUnidade;
                    //troca quantidades
                    int auxQtde = Principal.quantidades[i];
                    Principal.quantidades[i] = Principal.quantidades[j];
                    Principal.quantidades[j] = auxQtde;
                }
            }
        }
        //monta relatorio
        String relatorio = "LISTA DE PREÇOS\n\n";
        relatorio += "PRODUTOS\t\tUND\tPREÇO\n";
        relatorio += "-----------------------------\n";
        for (int i = 0; i < Principal.totalProdutos; i++) {
            relatorio += Principal.nomes[i] + "\t\t" + Principal.unidades[i] + "\t" + String.format("%.2f", Principal.precos[i]) + "\n";
        }

        JOptionPane.showMessageDialog(null, relatorio);

    }

    public static void balanco() {

        if (Principal.totalProdutos == 0) {
            JOptionPane.showMessageDialog(null, "nenhum produto cadastrado!");
            return;
        }
        String relatorio = "BALANÇO FÍSICO-FINANCEIRO\n\n";
        relatorio
                += "PRODUTO\t\tUND\tPREÇO\t\tQTDE\tTOTAL\n";
        relatorio += "-----------------------------\n";

        double totalEstoque = 0;
        for (int i = 0; i < Principal.totalProdutos; i++) {
            double totalProduto = Principal.precos[i] * Principal.quantidades[i];
            totalEstoque += totalProduto;
            relatorio += Principal.nomes[i] + "\t\t"
                    + Principal.unidades[i] + "\t"
                    + String.format("%.2f", Principal.precos[i]) + "\t\t"
                    + Principal.quantidades[i] + "\t"
                    + String.format("%.2f", totalProduto) + "\n";
        }
        relatorio += "-----------------------------\n";
        relatorio += "TOTAL DE ITENS NO ESTOQUE: " + Principal.totalProdutos + "\n";
        relatorio += "VALOR TOTAL DO ESTOQUE: " + String.format("%.2f", totalEstoque);

        JOptionPane.showMessageDialog(null, relatorio);
    }
}
