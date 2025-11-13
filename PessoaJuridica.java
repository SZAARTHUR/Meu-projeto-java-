public class PessoaJuridica extends Pessoa {

    private String cnpj; 
    private String razaoSocial;

    // ================================================================== Construtor
    public PessoaJuridica(String nome, String endereco, String telefone, String email,
                          String cnpj, String razaoSocial) {
        super(nome, endereco, telefone, email);
        this.cnpj = cnpj;
        this.razaoSocial = razaoSocial;
    }

    // ================================================================== Getters e Setters
    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

    // ================================================================= Sobrescrita do método exibirInfo
    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("CNPJ: " + cnpj);
        System.out.println("Razão Social: " + razaoSocial);
    }
}


