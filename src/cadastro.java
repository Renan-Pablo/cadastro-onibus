import java.util.Scanner;

public class cadastro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String escolhaSimOuNao;

        System.out.println("Ficha de Cadastro apra estudantes univertários e secundaristas de xibilandia.");
        do {
            System.out.println("1 - DADOS DO REQUERENTE:");
            System.out.print("Nome completo: ");
            String nomeCompleto = sc.nextLine();
            System.out.print("CPF: ");
            int cpf = sc.nextInt();
            System.out.print("Data de Nascimento: ");
            int data = sc.nextInt();
            System.out.print("Telefone: ");
            int numeroTelefone = sc.nextInt();
            System.out.print("E-mail: ");
            String email = sc.nextLine();
            sc.nextLine();
            System.out.print("Sexo: M(1) F(2): ");
            int digiteSexo = sc.nextInt();
            if (digiteSexo == 1){
                 char sexo = 'M';
            } else {
                char sexo = 'F';
            }
            System.out.println("ENDEREÇO:");
            System.out.print("Rua/Avenida: ");
            String nomeDaRua = sc.nextLine();
            sc.nextLine();
            System.out.print("N°: ");
            int numeroCasa = sc.nextInt();
            sc.nextLine();
            System.out.print("Bairro: ");
            String nomeBairro = sc.nextLine();
            System.out.print("\n Requerente é menor de idade? (1. Sim) (2. Não):");
            int menorOuMaior = sc.nextInt();
            switch (menorOuMaior){
                case 1:
                    System.out.println("2 - DADOS DO RESPONSÁVEL (Para menores de idade):");
                    System.out.print("Nome completo do responsável: ");
                    String nomeResponsavel = sc.nextLine();
                    System.out.println("Grau de parentesco: ");
                    String grauDeParentesco = sc.nextLine();
                    System.out.println("Telefone: ");
                    int telefoneResponsavel = sc.nextInt();
                    break;
                case 2:
                    System.out.println("Continuando...");
                    break;
            }
            sc.nextLine();
            System.out.println("\n3 - DADOS DO CURSO:");
            System.out.print("Nome da instituição: ");
            String nomeDaInstituicao = sc.nextLine();
            System.out.print("Sigla: ");
            String sigla = sc.nextLine();
            System.out.print("Curso: ");
            String nomeDoCurso = sc.nextLine();
            System.out.print("Período atual: ");
            int periodo = sc.nextInt();
            System.out.println("Modalidade (1. Técnico Integrado) (2. Técnico Subsequente) (3. Tecnólogo) (4. Superior): ");
            int modalidade = sc.nextInt();
            System.out.print("N° da matrícula: ");
            int numeroDaMatricula = sc.nextInt();
            System.out.print("Turno: ");
            String turno = sc.nextLine();
            System.out.println("Deseja fazer outra cadastro? ");
            escolhaSimOuNao = sc.nextLine();
        }while (escolhaSimOuNao.equalsIgnoreCase("Sim"));


    }
}
