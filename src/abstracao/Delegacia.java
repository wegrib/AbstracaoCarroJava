package abstracao;

// Classe Delegacia
public class Delegacia {

    // Atributos
    public String nome_delegacia;
    public String endereco;
    public String delegado_chefe;
    public int numero_viaturas;
    public String tipos_ocorrencias_atendidas;

    // Construtor
    public Delegacia(String nome_delegacia, String endereco, String delegado_chefe, int numero_viaturas, String tipos_ocorrencias_atendidas) {
        this.nome_delegacia = nome_delegacia;
        this.endereco = endereco;
        this.delegado_chefe = delegado_chefe;
        this.numero_viaturas = numero_viaturas;
        this.tipos_ocorrencias_atendidas = tipos_ocorrencias_atendidas;
    }

    // Métodos
    public void registrar_boletim_ocorrencia() {
        System.out.println(this.nome_delegacia + " está registrando um boletim de ocorrência.");
    }

    public void realizar_investigacao() {
        System.out.println(this.nome_delegacia + " está realizando uma investigação.");
    }

    public void atender_cidadao() {
        System.out.println(this.nome_delegacia + " está atendendo um cidadão.");
    }
}