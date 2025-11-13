public class Advogado extends PessoaFisica { //==========herda os dados de PessoaFisica

    private String oab; // Número de registro do advogado

    //================================================== GET e SET
    public String getOab() {
        return oab;
    }

    public void setOab(String oab) {
        this.oab = oab;
    }

    //================================================== Construtor
    public Advogado(String nome, String endereco, String telefone, String email,
                    long cpf, int rg, String dataNascimento, String oab) {

        // Chama o construtor da classe PessoaFisica
        super(nome, endereco, telefone, email, cpf, rg, dataNascimento);

        // Define o número da OAB
        this.oab = oab;
    }

    //================================================== Sobrescrita do método exibirInfo
    @Override
    public void exibirInfo() {
        super.exibirInfo(); // exibe nome, endereço, telefone, email, cpf, rg e dataNascimento
        System.out.println("OAB: " + oab);
    }
}
