package abstracao;

public class TesteEntidades {

    public static void main(String[] args) {

        // --- Testando a entidade Fazenda ---
        System.out.println("--- Testando a Entidade Fazenda ---");
        Fazenda fazenda1 = new Fazenda("Fazenda Vó Gertrudes", "Rua do Sossego, 123", 200.5, "Grãos", 0);
        Fazenda fazenda2 = new Fazenda("Fazenda Pôr do Sol", "Estrada da Felicidade, 456", 150.0, "Gado", 500);

        // Imprimindo 1 atributo e 1 método de fazenda1
        System.out.println("Nome da Fazenda 1: " + fazenda1.nome_fazenda);
        fazenda1.cultivar_plantacao();

        System.out.println(); // Pular linha para organizar

        // --- Testando a entidade Delegacia ---
        System.out.println("--- Testando a Entidade Delegacia ---");
        Delegacia delegacia1 = new Delegacia("3° Distrito Policial", "Av. Central, 789", "Delegado Rocha", 5, "Furtos, Roubos");
        Delegacia delegacia2 = new Delegacia("75° DP - Bairro Novo", "Rua da Paz, 101", "Delegada Helena", 3, "Violência Doméstica, Tráfico");

        // Imprimindo 1 atributo e 1 método de delegacia1
        System.out.println("Nome da Delegacia 1: " + delegacia1.nome_delegacia);
        delegacia1.atender_cidadao();
        
        System.out.println();

        // --- Testando a entidade Igreja ---
        System.out.println("--- Testando a Entidade Igreja ---");
        Igreja igreja1 = new Igreja("Igreja da Redenção", "Praça da Fé, 202", "Cristã", 300, "Domingo 10h");
        Igreja igreja2 = new Igreja("Templo da Luz Divina", "Alameda dos Anjos, 303", "Espiritualista", 150, "Sábado 19h");

        // Imprimindo 1 atributo e 1 método de igreja1
        System.out.println("Denominação da Igreja 1: " + igreja1.denominacao_religiosa);
        igreja1.realizar_culto();
    }
}