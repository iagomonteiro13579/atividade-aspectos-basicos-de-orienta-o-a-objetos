import java.util.Scanner;

public class SistemaBanco {

    public static void main(String[] args) {

        BancoService banco = new BancoService();
        Scanner leia = new Scanner(System.in);

        Conta contaLogada = null;

       
        while (contaLogada == null) {

            System.out.println("\nLOGIN");

            System.out.print("Agência: ");
            String agencia = leia.nextLine();

            System.out.print("Conta: ");
            String numConta = leia.nextLine();

            System.out.print("Senha: ");
            String senha = leia.nextLine();

            contaLogada = autenticar(banco, agencia, numConta, senha);

            if (contaLogada == null) {
                System.out.println("Dados inválidos, tente novamente.\n");
            }
        }

        System.out.println("Bem-vindo, " + contaLogada.getTitular());

        int opcao = -1;

        // MENU
        while (opcao != 0) {

            System.out.println("\n1 - Ver saldo");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("0 - Sair");

            opcao = leia.nextInt();

            if (opcao == 1) {
                System.out.println("Saldo: " + contaLogada.verificarSaldo());
            }

            if (opcao == 2) {
                System.out.print("Valor: ");
                double valor = leia.nextDouble();
                contaLogada.depositar(valor);
            }

            if (opcao == 3) {
                System.out.print("Valor: ");
                double valor = leia.nextDouble();
                contaLogada.sacar(valor);
            }

        }

        leia.close();
    }

    public static Conta autenticar(BancoService banco,
                                   String agencia,
                                   String numConta,
                                   String senha) {

        for (Conta conta : banco.getContas()) {

            if (conta.getAgencia().equals(agencia)
                    && conta.getNumConta().equals(numConta)
                    && conta.getSenha().equals(senha)) {

                return conta;
            }
        }

        return null;
    }
}