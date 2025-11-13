public class Juiz extends PessoaFisica { //==========herda os dados de PessoaFisica

    private String matricula; // matrícula funcional do juiz

    //================================================== Get e Set
    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    //================================================== Construtor
    public Juiz(String nome, String endereco, String telefone, String email,
                long cpf, int rg, String dataNascimento, String matricula) {
        
        // chama o construtor de PessoaFisica
        super(nome, endereco, telefone, email, cpf, rg, dataNascimento);
        
        // define a matrícula do juiz
        this.matricula = matricula;
    }

    //================================================== Sobrescrita do método exibirInfo
    @Override
    public void exibirInfo() {
        super.exibirInfo(); // exibe nome, endereço, telefone, email, cpf, rg e data de nascimento
        System.out.println("Matrícula: " + matricula);
    }
}


