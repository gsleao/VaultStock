
import javax.swing.JOptionPane;

public class Reajuste {

    public static void menuReajuste() {
        int opcao = -1;

        do {
            opcao = Integer.parseInt(JOptionPane.showInputDialog(
                    "VAULTSTOCK COMERCIO DE PRODUTOS LTDA.\n"
                    + "SISTEMA DE CONTROLE DE ESTOQUE\n\n"
                    + "REAJUSTE DE PREÇOS\n\n"
                    + "1 - REAJUSTE GERAL\n"
                    + "2 - REAJUSTE DE UM PRODUTO\n"
                    + "0 - RETORNAR\n\n"
                    + "OPÇÃO: "
            ));

            switch (opcao) {
                case 1:
                    reajusteGeral();
                    break;
                case 2:
                    reajusteProduto();
                    break;
                case 0:
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida!");
                    break;
            }
        } while (opcao != 0);
    }

    public static void reajusteGeral() {
        if (Principal.totalProdutos == 0) {
            JOptionPane.showMessageDialog(null, "Nenhum produto cadastrado!");
            return;
        }

        double percentual = 0;
        do {
            percentual = Double.parseDouble(JOptionPane.showInputDialog(
                    "REAJUSTE GERAL\n\n"
                    + "PERCENTUAL DE REAJUSTE: "
            ));
            if (percentual <= 0) {
                JOptionPane.showMessageDialog(null, "Percentual deve ser maior que zero!");
            }
        } while (percentual <= 0);

        String confirma = JOptionPane.showInputDialog(
                "Confirma reajuste de " + percentual + "% em todos os produtos? (S/N)"
        );

        if (confirma.equalsIgnoreCase("S")) {
            for (int i = 0; i < Principal.totalProdutos; i++) {
            Principal.precos[i] = Math.round((Principal.precos[i] + Principal.precos[i] * (percentual / 100)) * 100.0) / 100.0;
            }
            JOptionPane.showMessageDialog(null, "Reajuste realizado com sucesso!");
        }
    }

    public static void reajusteProduto() {
        if (Principal.totalProdutos == 0) {
            JOptionPane.showMessageDialog(null, "Nenhum produto cadastrado!");
            return;
        }

        String nome = JOptionPane.showInputDialog("REAJUSTE DE PRODUTO\n\nDIGITE O NOME DO PRODUTO: ");
        int pos = -1;

        for (int i = 0; i < Principal.totalProdutos; i++) {
            if (Principal.nomes[i].equalsIgnoreCase(nome)) {
                pos = i;
                break;
            }
        }

        if (pos == -1) {
            JOptionPane.showMessageDialog(null, "Produto não encontrado!");
        } else {
            double percentual = 0;
            do {
                percentual = Double.parseDouble(JOptionPane.showInputDialog(
                        "PRODUTO: " + Principal.nomes[pos] + "\n"
                        + "PREÇO ATUAL: " + Principal.precos[pos] + "\n\n"
                        + "PERCENTUAL DE REAJUSTE: "
                ));
                if (percentual <= 0) {
                    JOptionPane.showMessageDialog(null, "Percentual deve ser maior que zero!");
                }
            } while (percentual <= 0);

            String confirma = JOptionPane.showInputDialog(
                    "Confirma reajuste de " + percentual + "% no produto " + Principal.nomes[pos] + "? (S/N)"
            );

            if (confirma.equalsIgnoreCase("S")) {
            Principal.precos[pos] = Math.round((Principal.precos[pos] + Principal.precos[pos] * (percentual / 100)) * 100.0) / 100.0;
                JOptionPane.showMessageDialog(null, "Reajuste realizado com sucesso!");
            }
        }
    }
} // fecha a classe Reajuste 
