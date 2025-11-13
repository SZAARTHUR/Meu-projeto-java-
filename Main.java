import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Controle controle = new Controle();
        Scanner sc = new Scanner(System.in);

        int opc;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Cadastrar Pessoa Física");
            System.out.println("2 - Cadastrar Pessoa Jurídica");
            System.out.println("3 - Listar Pessoas Físicas");
            System.out.println("4 - Listar Pessoas Jurídicas");
            System.out.println("5 - Cadastrar Advogado");
            System.out.println("6 - Cadastrar Juiz");
            System.out.println("7 - Listar Advogados");    
            System.out.println("8 - Listar Juízes");       
            System.out.println("9 - Cadastrar Processo");
            System.out.println("10 - Listar Processos");
            System.out.println("11 - Registrar Resolução");
            System.out.println("12 - Listar Resoluções");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opc = sc.nextInt();
            sc.nextLine(); // Limpa a quebra de linha do teclado

            switch (opc) {
                case 1 -> controle.cadastrarPessoaFisica();
                case 2 -> controle.cadastrarPessoaJuridica();
                case 3 -> controle.listarPessoasFisicas();
                case 4 -> controle.listarPessoasJuridicas();
                case 5 -> controle.cadastrarAdvogado();
                case 6 -> controle.cadastrarJuiz();
                case 7 -> controle.listarAdvogados();      
                case 8 -> controle.listarJuizes();         
                case 9 -> controle.cadastrarProcesso();
                case 10 -> controle.listarProcessos();
                case 11 -> controle.resolucao();
                case 12 -> controle.listarResolucoes();
                case 0 -> System.out.println("Encerrando o sistema...");
                default -> System.out.println("Opção inválida. Tente novamente.");
            }

        } while (opc != 0);

        sc.close();
    }
}





