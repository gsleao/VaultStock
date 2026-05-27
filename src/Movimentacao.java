import javax.swing.JOptionPane;

public class Movimentacao {

    
     //menu de movimentação.
     
    public static void menuMovimentacao() {
        int opcao = -1;

        do {
            opcao = Integer.parseInt(JOptionPane.showInputDialog(
                    "VAULTSTOCK COMERCIO DE PRODUTOS LTDA.\n"
                    + "SISTEMA DE CONTROLE DE ESTOQUE\n\n"
                    + "MOVIMENTAÇÃO\n\n"
                    + "1 - ENTRADA\n"
                    + "2 - SAÍDA\n"
                    + "0 - RETORNAR\n\n"
                    + "OPÇÃO: "
            ));

            switch (opcao) {
                case 1:
                    entrada();
                    break;
                case 2:
                    saida();
                    break;
                case 0:
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida!");
                    break;
            }
        } while (opcao != 0);
    }

    
    // Entrada de produto.
     
    public static void entrada() {
        String novaEntrada = "S";

        do {
            String nome = JOptionPane.showInputDialog("MOVIMENTAÇÃO - ENTRADA\n\nDIGITE O NOME DO PRODUTO: ");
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
                int qtdeEntrada = -1;
                do {
                    qtdeEntrada = Integer.parseInt(JOptionPane.showInputDialog(
                            "PRODUTO: " + Principal.nomes[pos] + "\n"
                            + "QTDE ATUAL: " + Principal.quantidades[pos] + "\n\n"
                            + "QTDE ENTRADA: "
                    ));
                    if (qtdeEntrada <= 0) {
                        JOptionPane.showMessageDialog(null, "Quantidade deve ser maior que zero!");
                    }
                } while (qtdeEntrada <= 0);

                int qtdeFinal = Principal.quantidades[pos] + qtdeEntrada;

                String confirma = JOptionPane.showInputDialog(
                        "PRODUTO: " + Principal.nomes[pos] + "\n"
                        + "QTDE ATUAL: " + Principal.quantidades[pos] + "\n"
                        + "QTDE ENTRADA: " + qtdeEntrada + "\n"
                        + "QTDE FINAL: " + qtdeFinal + "\n\n"
                        + "CONFIRMA ENTRADA (S/N)? "
                );

                if (confirma.equalsIgnoreCase("S")) {
                    Principal.quantidades[pos] = qtdeFinal;
                    JOptionPane.showMessageDialog(null, "Entrada realizada com sucesso!");
                }
            }

            novaEntrada = JOptionPane.showInputDialog("NOVA ENTRADA (S/N)? ");

        } while (novaEntrada.equalsIgnoreCase("S"));
    }

    
     //saída de produto.
     
    public static void saida() {
        String novaSaida = "S";

        do {
            String nome = JOptionPane.showInputDialog("MOVIMENTAÇÃO - SAÍDA\n\nDIGITE O NOME DO PRODUTO: ");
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
                int qtdeSaida = -1;
                do {
                    qtdeSaida = Integer.parseInt(JOptionPane.showInputDialog(
                            "PRODUTO: " + Principal.nomes[pos] + "\n"
                            + "QTDE ATUAL: " + Principal.quantidades[pos] + "\n\n"
                            + "QTDE SAÍDA: "
                    ));
                    if (qtdeSaida <= 0) {
                        JOptionPane.showMessageDialog(null, "Quantidade deve ser maior que zero!");
                    } else if (qtdeSaida > Principal.quantidades[pos]) {
                        JOptionPane.showMessageDialog(null, "Quantidade insuficiente em estoque!");
                        qtdeSaida = -1;
                    }
                } while (qtdeSaida <= 0);

                int qtdeFinal = Principal.quantidades[pos] - qtdeSaida;

                String confirma = JOptionPane.showInputDialog(
                        "PRODUTO: " + Principal.nomes[pos] + "\n"
                        + "QTDE ATUAL: " + Principal.quantidades[pos] + "\n"
                        + "QTDE SAÍDA: " + qtdeSaida + "\n"
                        + "QTDE FINAL: " + qtdeFinal + "\n\n"
                        + "CONFIRMA SAÍDA (S/N)? "
                );

                if (confirma.equalsIgnoreCase("S")) {
                    Principal.quantidades[pos] = qtdeFinal;
                    JOptionPane.showMessageDialog(null, "Saída realizada com sucesso!");
                }
            }

            novaSaida = JOptionPane.showInputDialog("NOVA SAÍDA (S/N)? ");

        } while (novaSaida.equalsIgnoreCase("S"));
    }
}