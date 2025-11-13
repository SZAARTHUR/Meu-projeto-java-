public class Processo {

    private int numero;
    private String autor;
    private String reu;
    private String advogado;
    private String juiz;
    //===============================================================Construtor
    public Processo(int numero, String autor, String reu, String advogado, String juiz) {
        this.numero = numero;
        this.autor = autor;
        this.reu = reu;
        this.advogado = advogado;
        this.juiz = juiz;
    }
    //===============================================================Get e Set 
    public int getNumero() {
        return numero;
    }

    public String getAutor() {
        return autor;
    }

    public String getReu() {
        return reu;
    }

    public String getAdvogado() {
        return advogado;
    }

    public String getJuiz() {
        return juiz;
    }

    public void exibirInfo() {
        System.out.println("\nProcesso nº " + numero);
        System.out.println("Autor: " + autor);
        System.out.println("Réu: " + reu);
        System.out.println("Advogado: " + advogado);
        System.out.println("Juiz: " + juiz);
    }
}

