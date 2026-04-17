import java.util.Scanner;

class Funcionario {
    private int id;
    private String nome;
    private double salario;

  
    public Funcionario(int id, String nome, double salario) {
        this.id = id;
        this.nome = nome;
        this.salario = salario;
    }

   
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }

   
    public void aumentarSalario(double porcentagem) {
        salario += salario * porcentagem / 100;
    }
}

public class CadastrodeUsuario {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos funcionarios serao cadastrados? ");
        int n = sc.nextInt();

        Funcionario[] funcionarios = new Funcionario[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Funcionario #" + (i + 1));

            System.out.print("Id: ");
            int id = sc.nextInt();

            sc.nextLine();

            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("Salario: ");
            double salario = sc.nextDouble();

            funcionarios[i] = new Funcionario(id, nome, salario);

            System.out.println();
        }

        Funcionario funcionarioEncontrado = null;

  
        while (funcionarioEncontrado == null) {
            System.out.print("Informe o Id do funcionario que tera aumento salarial: ");
            int idBusca = sc.nextInt();

            for (int i = 0; i < n; i++) {
                if (funcionarios[i].getId() == idBusca) {
                    funcionarioEncontrado = funcionarios[i];
                    break;
                }
            }

            if (funcionarioEncontrado == null) {
                System.out.println("Digite um id valido.");
            }
        }

        System.out.print("Digite a porcentagem: ");
        double porcentagem = sc.nextDouble();

        funcionarioEncontrado.aumentarSalario(porcentagem);

        System.out.println("\nLista de funcionarios:");
        for (int i = 0; i < n; i++) {
            System.out.println(funcionarios[i].getId() + ", "
                    + funcionarios[i].getNome() + ", "
                    + funcionarios[i].getSalario());
        }

        sc.close();
    }
}