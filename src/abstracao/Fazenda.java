package abstracao;

// Classe Fazenda
public class Fazenda {

    // Atributos
    public String nome_fazenda;
    public String endereco;
    public double tamanho_area;
    public String tipo_producao;
    public int numero_animais;

    // Construtor
    public Fazenda(String nome_fazenda, String endereco, double tamanho_area, String tipo_producao, int numero_animais) {
        this.nome_fazenda = nome_fazenda;
        this.endereco = endereco;
        this.tamanho_area = tamanho_area;
        this.tipo_producao = tipo_producao;
        this.numero_animais = numero_animais;
    }

    // Métodos
    public void cultivar_plantacao() {
        System.out.println(this.nome_fazenda + " está cultivando a plantação.");
    }

    public void ordenhar_gado() {
        System.out.println(this.nome_fazenda + " está ordenhando o gado.");
    }

    public void colher_frutos() {
        System.out.println(this.nome_fazenda + " está colhendo os frutos.");
    }
}