import javax.swing.JOptionPane;

public class Cadastro {

    
     //Menu de cadastro de produtos.
     
    public static void menuCadastro() {
        int opcao = -1;

        do {
            opcao = Integer.parseInt(JOptionPane.showInputDialog(
                    "VAULTSTOCK COMERCIO DE PRODUTOS LTDA.\n"
                    + "SISTEMA DE CONTROLE DE ESTOQUE\n\n"
                    + "CADASTRO DE PRODUTOS\n\n"
                    + "1 - INCLUSÃO\n"
                    + "2 - ALTERAÇÃO\n"
                    + "3 - CONSULTA\n"
                    + "4 - EXCLUSÃO\n"
                    + "0 - RETORNAR\n\n"
                    + "OPÇÃO: "
            ));

            switch (opcao) {
                case 1:
                    inclusao();
                    break;
                case 2:
                    alteracao();
                    break;
                case 3:
                    consulta();
                    break;
                case 4:
                    exclusao();
                    break;
                case 0:
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida!");
                    break;
            }
        } while (opcao != 0);
    }

    
      //Inclusão de produto.
 
    public static void inclusao() {
        String novaNota = "S";

        do {
            if (Principal.totalProdutos >= Principal.MAX) {
                JOptionPane.showMessageDialog(null, "Estoque cheio! Não é possível incluir mais produtos.");
                return;
            }

            // Lê o nome e valida se já existe
            String nome = "";
            boolean nomeValido = false;
            do {
                nome = JOptionPane.showInputDialog("INCLUSÃO DE PRODUTO\n\nNOME: ");
                nomeValido = true;
                for (int i = 0; i < Principal.totalProdutos; i++) {
                    if (Principal.nomes[i].equalsIgnoreCase(nome)) {
                        JOptionPane.showMessageDialog(null, "Produto já cadastrado! Digite outro nome.");
                        nomeValido = false;
                        break;
                    }
                }
            } while (!nomeValido);

            // Lê o preço e valida
            double preco = 0;
            do {
                preco = Double.parseDouble(JOptionPane.showInputDialog("PREÇO: "));
                if (preco <= 0) {
                    JOptionPane.showMessageDialog(null, "Preço deve ser maior que zero!");
                }
            } while (preco <= 0);

            // Lê a unidade
            String unidade = JOptionPane.showInputDialog("UNIDADE: ");

            // Lê a quantidade e valida
            int quantidade = -1;
            do {
                quantidade = Integer.parseInt(JOptionPane.showInputDialog("QUANTIDADE: "));
                if (quantidade < 0) {
                    JOptionPane.showMessageDialog(null, "Quantidade deve ser maior ou igual a zero!");
                }
            } while (quantidade < 0);

            // Confirmação
            String confirma = JOptionPane.showInputDialog(
                    "NOME: " + nome + "\n"
                    + "PREÇO: " + preco + "\n"
                    + "UNIDADE: " + unidade + "\n"
                    + "QUANTIDADE: " + quantidade + "\n\n"
                    + "CONFIRMA INCLUSÃO (S/N)? "
            );

            if (confirma.equalsIgnoreCase("S")) {
                Principal.nomes[Principal.totalProdutos] = nome;
                Principal.precos[Principal.totalProdutos] = preco;
                Principal.unidades[Principal.totalProdutos] = unidade;
                Principal.quantidades[Principal.totalProdutos] = quantidade;
                Principal.totalProdutos++;
                JOptionPane.showMessageDialog(null, "Produto incluído com sucesso!");
            }

            novaNota = JOptionPane.showInputDialog("NOVA INCLUSÃO (S/N)? ");

        } while (novaNota.equalsIgnoreCase("S"));
    }

    
     //Alteração de produto.
 
    public static void alteracao() {
        String novaAlteracao = "S";

        do {
            String nome = JOptionPane.showInputDialog("ALTERAÇÃO DE PRODUTO\n\nDIGITE O NOME DO PRODUTO: ");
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
                // Lê o novo preço
                double preco = 0;
                do {
                    preco = Double.parseDouble(JOptionPane.showInputDialog(
                            "NOME: " + Principal.nomes[pos] + "\n\n"
                            + "NOVO PREÇO: "
                    ));
                    if (preco <= 0) {
                        JOptionPane.showMessageDialog(null, "Preço deve ser maior que zero!");
                    }
                } while (preco <= 0);

                // Lê a nova unidade
                String unidade = JOptionPane.showInputDialog("NOVA UNIDADE: ");

                // Lê a nova quantidade
                int quantidade = -1;
                do {
                    quantidade = Integer.parseInt(JOptionPane.showInputDialog("NOVA QUANTIDADE: "));
                    if (quantidade < 0) {
                        JOptionPane.showMessageDialog(null, "Quantidade deve ser maior ou igual a zero!");
                    }
                } while (quantidade < 0);

                // Confirmação
                String confirma = JOptionPane.showInputDialog(
                        "NOME: " + Principal.nomes[pos] + "\n"
                        + "PREÇO: " + preco + "\n"
                        + "UNIDADE: " + unidade + "\n"
                        + "QUANTIDADE: " + quantidade + "\n\n"
                        + "CONFIRMA ALTERAÇÃO (S/N)? "
                );

                if (confirma.equalsIgnoreCase("S")) {
                    Principal.precos[pos] = preco;
                    Principal.unidades[pos] = unidade;
                    Principal.quantidades[pos] = quantidade;
                    JOptionPane.showMessageDialog(null, "Produto alterado com sucesso!");
                }
            }

            novaAlteracao = JOptionPane.showInputDialog("NOVA ALTERAÇÃO (S/N)? ");

        } while (novaAlteracao.equalsIgnoreCase("S"));
    }

    
     // Consulta de produto.
     
    public static void consulta() {
        String novaConsulta = "S";

        do {
            String nome = JOptionPane.showInputDialog("CONSULTA DE PRODUTO\n\nDIGITE O NOME DO PRODUTO: ");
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
                JOptionPane.showMessageDialog(null,
                        "NOME: " + Principal.nomes[pos] + "\n"
                        + "PREÇO: " + Principal.precos[pos] + "\n"
                        + "UNIDADE: " + Principal.unidades[pos] + "\n"
                        + "QUANTIDADE: " + Principal.quantidades[pos]
                );
            }

            novaConsulta = JOptionPane.showInputDialog("NOVA CONSULTA (S/N)? ");

        } while (novaConsulta.equalsIgnoreCase("S"));
    }

    
     //Exclusão de produto.
     
    public static void exclusao() {
        String novaExclusao = "S";

        do {
            String nome = JOptionPane.showInputDialog("EXCLUSÃO DE PRODUTO\n\nDIGITE O NOME DO PRODUTO: ");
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
                String confirma = JOptionPane.showInputDialog(
                        "NOME: " + Principal.nomes[pos] + "\n"
                        + "PREÇO: " + Principal.precos[pos] + "\n"
                        + "UNIDADE: " + Principal.unidades[pos] + "\n"
                        + "QUANTIDADE: " + Principal.quantidades[pos] + "\n\n"
                        + "CONFIRMA EXCLUSÃO (S/N)? "
                );

                if (confirma.equalsIgnoreCase("S")) {
                    // Desloca os elementos para preencher o espaço
                    for (int i = pos; i < Principal.totalProdutos - 1; i++) {
                        Principal.nomes[i] = Principal.nomes[i + 1];
                        Principal.precos[i] = Principal.precos[i + 1];
                        Principal.unidades[i] = Principal.unidades[i + 1];
                        Principal.quantidades[i] = Principal.quantidades[i + 1];
                    }
                    Principal.totalProdutos--;
                    JOptionPane.showMessageDialog(null, "Produto excluído com sucesso!");
                }
            }

            novaExclusao = JOptionPane.showInputDialog("NOVA EXCLUSÃO (S/N)? ");

        } while (novaExclusao.equalsIgnoreCase("S"));
    }
}