package abstracao;

// Classe Igreja
public class Igreja {

    // Atributos
    public String nome_igreja;
    public String endereco;
    public String denominacao_religiosa;
    public int numero_membros;
    public String horario_cultos;

    // Construtor
    public Igreja(String nome_igreja, String endereco, String denominacao_religiosa, int numero_membros, String horario_cultos) {
        this.nome_igreja = nome_igreja;
        this.endereco = endereco;
        this.denominacao_religiosa = denominacao_religiosa;
        this.numero_membros = numero_membros;
        this.horario_cultos = horario_cultos;
    }

    // Métodos
    public void realizar_culto() {
        System.out.println(this.nome_igreja + " está realizando um culto.");
    }

    public void celebrar_casamento() {
        System.out.println(this.nome_igreja + " está celebrando um casamento.");
    }

    public void organizar_evento_religioso() {
        System.out.println(this.nome_igreja + " está organizando um evento religioso.");
    }
}