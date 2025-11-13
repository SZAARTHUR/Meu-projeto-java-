import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Controle {

    Scanner sc = new Scanner(System.in);

    private ArrayList<PessoaFisica> pessoasFisicas = new ArrayList<>();
    private ArrayList<PessoaJuridica> pessoasJuridicas = new ArrayList<>();
    private ArrayList<Advogado> advogados = new ArrayList<>();
    private ArrayList<Juiz> juizes = new ArrayList<>();
    private ArrayList<Processo> processos = new ArrayList<>();
    private ArrayList<Resolucao> resolucoes = new ArrayList<>();

    //========================================================== CADASTRAR PESSOA FÍSICA
    public void cadastrarPessoaFisica() {
        System.out.println("\n--- Cadastro de Pessoa Física ---");
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Endereço: ");
        String endereco = sc.nextLine();
        System.out.print("Telefone: ");
        String telefone = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("CPF: ");
        long cpf = Long.parseLong(sc.nextLine());
        System.out.print("RG: ");
        int rg = Integer.parseInt(sc.nextLine());
        System.out.print("Data de nascimento: ");
        String dataNasc = sc.nextLine();

        pessoasFisicas.add(new PessoaFisica(nome, endereco, telefone, email, cpf, rg, dataNasc));
        System.out.println("Pessoa Física cadastrada com sucesso!");
    }

    //========================================================= CADASTRAR PESSOA JURÍDICA
    public void cadastrarPessoaJuridica() {
        System.out.println("\n--- Cadastro de Pessoa Jurídica ---");
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Endereço: ");
        String endereco = sc.nextLine();
        System.out.print("Telefone: ");
        String telefone = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("CNPJ: ");
        String cnpj = sc.nextLine();
        System.out.print("Razão Social: ");
        String razaoSocial = sc.nextLine();

        pessoasJuridicas.add(new PessoaJuridica(nome, endereco, telefone, email, cnpj, razaoSocial));
        System.out.println("Pessoa Jurídica cadastrada com sucesso!");
    }

    //========================================================= CADASTRAR ADVOGADO
    public void cadastrarAdvogado() {
        System.out.println("\n--- Cadastro de Advogado ---");
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Endereço: ");
        String endereco = sc.nextLine();
        System.out.print("Telefone: ");
        String telefone = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("CPF: ");
        long cpf = Long.parseLong(sc.nextLine());
        System.out.print("RG: ");
        int rg = Integer.parseInt(sc.nextLine());
        System.out.print("Data de nascimento: ");
        String dataNasc = sc.nextLine();
        System.out.print("OAB: ");
        String oab = sc.nextLine();

        advogados.add(new Advogado(nome, endereco, telefone, email, cpf, rg, dataNasc, oab));
        System.out.println("Advogado cadastrado com sucesso!");
    }

    //======================================================== CADASTRAR JUIZ
    public void cadastrarJuiz() {
        System.out.println("\n--- Cadastro de Juiz ---");
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Endereço: ");
        String endereco = sc.nextLine();
        System.out.print("Telefone: ");
        String telefone = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("CPF: ");
        long cpf = Long.parseLong(sc.nextLine());
        System.out.print("RG: ");
        int rg = Integer.parseInt(sc.nextLine());
        System.out.print("Data de nascimento: ");
        String dataNasc = sc.nextLine();
        System.out.print("Matrícula: ");
        String matricula = sc.nextLine();

        juizes.add(new Juiz(nome, endereco, telefone, email, cpf, rg, dataNasc, matricula));
        System.out.println("Juiz cadastrado com sucesso!");
    }

    // LISTAGENS Aqui professora eu pesquisei como podia deixar meu codigo mais limpo
    //e encontrei esse forEach não me lembro de ter usado ele nas auals mas ficou mais limpo o codigo
    //vou te mandar por email como estava fazendo antes de usar o ForEach.

    public void listarPessoasFisicas() { pessoasFisicas.forEach(PessoaFisica::exibirInfo); }
    public void listarPessoasJuridicas() { pessoasJuridicas.forEach(PessoaJuridica::exibirInfo); }
    public void listarAdvogados() { advogados.forEach(Advogado::exibirInfo); }
    public void listarJuizes() { juizes.forEach(Juiz::exibirInfo); }

    //=========================================================== PROCESSO
    public void cadastrarProcesso() {
        System.out.println("\n--- Cadastro de Processo ---");
        System.out.print("Número: ");
        int numero = Integer.parseInt(sc.nextLine());
        System.out.print("Autor: ");
        String autor = sc.nextLine();
        System.out.print("Réu: ");
        String reu = sc.nextLine();
        System.out.print("Advogado: ");
        String advogado = sc.nextLine();
        System.out.print("Juiz: ");
        String juiz = sc.nextLine();

        processos.add(new Processo(numero, autor, reu, advogado, juiz));
        System.out.println("Processo cadastrado!");
    }

    public void listarProcessos() { processos.forEach(Processo::exibirInfo); }

    //========================================================== RESOLUÇÃO
    public void resolucao() {
        System.out.println("\n--- Registrar Resolução ---");
        System.out.print("Descrição: ");
        String descricao = sc.nextLine();
        System.out.print("Data: ");
        LocalDate data = LocalDate.parse(sc.nextLine());
        System.out.print("Juiz responsável: ");
        String juiz = sc.nextLine();
        System.out.print("Número do Processo: ");
        String numero = sc.nextLine();

        resolucoes.add(new Resolucao(descricao, data, juiz, numero));
        System.out.println("Resolução registrada!");
    }

    public void listarResolucoes() { resolucoes.forEach(Resolucao::exibirResolucao); }
}
