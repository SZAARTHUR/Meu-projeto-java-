import java.time.LocalDate;
public class Resolucao {

    private String descricao;
    private LocalDate data;
    private String juiz;
    private String casoNumero;
//==========================================================GET e SET 
    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getJuiz() {
        return juiz;
    }

    public void setJuiz(String juiz) {
        this.juiz = juiz;
    }

    public String getCasoNumero() {
        return casoNumero;
    }

    public void setCasoNumero(String casoNumero) {
        this.casoNumero = casoNumero;
    }

    //====================================================CONSTRUTOR
    public Resolucao(String descricao, LocalDate data, String juiz, String casoNumero) {
        this.descricao = descricao;
        this.data = data;
        this.juiz = juiz;
        this.casoNumero = casoNumero;
    }
    
   
    public void exibirResolucao() {
        System.out.println("\n--- Resolução ---");
        System.out.println("Data: " + data);
        System.out.println("Juiz: " + juiz);
        System.out.println("Descrição: " + descricao);
        System.out.println("CasoNumero: " + casoNumero);
    }

}