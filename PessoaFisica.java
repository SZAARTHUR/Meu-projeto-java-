public class PessoaFisica extends Pessoa { //=========herda os dados da classe Pessoa

    private long cpf;            // CPF da pessoa física
    private int rg;              // RG da pessoa física
    private String dataNascimento; // Data de nascimento

    //================================================== Construtor
    public PessoaFisica(String nome, String endereco, String telefone, String email,
                        long cpf, int rg, String dataNascimento) {

        // chama o construtor da classe mãe (Pessoa)
        super(nome, endereco, telefone, email);

        // recebe os valores informados no cadastro
        this.cpf = cpf;
        this.rg = rg;
        this.dataNascimento = dataNascimento;
    }

    //================================================== Sobrescrita do método exibirInfo
    @Override
    public void exibirInfo() {
        super.exibirInfo(); // exibe nome, endereço, telefone e email
        System.out.println("CPF: " + cpf);
        System.out.println("RG: " + rg);
        System.out.println("Data de Nascimento: " + dataNascimento);
    }
}




