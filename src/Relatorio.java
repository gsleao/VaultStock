
import javax.swing.JOptionPane;

public class Relatorio {

    public static void menuRelatorio() {
        int opcao = -1;
        do {
            opcao = Integer.parseInt(JOptionPane.showInputDialog("VAULTSTOCK COMERCIO DE PRODUTOS LTDA. \n" + "SISTEMA DE CONTROLE DE ESTOQUE\n\n"
                    + "RELATORIOS\n\n"
                    + "1 - LISTA DE PRECOS\n"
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
        System.out.println("================================");
        System.out.println("        LISTA DE PRECOS         ");
        System.out.println("================================");
        System.out.printf("%-25s %-5s %s%n", "PRODUTO", "UND", "PRECO");
        System.out.println("--------------------------------");
        for (int i = 0; i < Principal.totalProdutos; i++) {
            System.out.printf("%-25s %-5s R$ %.2f%n",
                    Principal.nomes[i],
                    Principal.unidades[i],
                    Principal.precos[i]);
        }
        System.out.println("================================");
        JOptionPane.showMessageDialog(null, "Relatório exibido no console!");
    }

    public static void balanco() {
        if (Principal.totalProdutos == 0) {
            JOptionPane.showMessageDialog(null, "Nenhum produto cadastrado!");
            return;
        }

        System.out.println("================================================");
        System.out.println("       BALANÇO FÍSICO-FINANCEIRO                ");
        System.out.println("================================================");
        System.out.printf("%-25s %-5s %-10s %-6s %s%n", "PRODUTO", "UND", "PRECO", "QTDE", "TOTAL");
        System.out.println("------------------------------------------------");

        double totalEstoque = 0;
        for (int i = 0; i < Principal.totalProdutos; i++) {
            double totalProduto = Principal.precos[i] * Principal.quantidades[i];
            totalEstoque += totalProduto;
            System.out.printf("%-25s %-5s R$ %-8.2f %-6d R$ %.2f%n",
                    Principal.nomes[i],
                    Principal.unidades[i],
                    Principal.precos[i],
                    Principal.quantidades[i],
                    totalProduto);
        }

        System.out.println("------------------------------------------------");
        System.out.println("TOTAL DE ITENS NO ESTOQUE: " + Principal.totalProdutos);
        System.out.printf("VALOR TOTAL DO ESTOQUE: R$ %.2f%n", totalEstoque);
        System.out.println("================================================");
        JOptionPane.showMessageDialog(null, "Relatório exibido no console!");

    }
}
