package abstracao;

public class TesteCarro {
	
	    public static void main(String[] args) {
	        // Criando um objeto da classe Carro
	        Carro meuCarro = new Carro("Vermelho", "Fusquinha", 45.0);
	        
	        System.out.println("--- Status Inicial do Carro ---");
	        System.out.println("Cor: " + meuCarro.cor);
	        System.out.println("Modelo: " + meuCarro.modelo);
	        System.out.println("Status: " + (meuCarro.ligado ? "Ligado" : "Desligado"));
	        System.out.println("--------------------------------\n");
	        
	        System.out.println("--- Ações ---");
	        
	        // 1. Tentando acelerar com o carro desligado (não deve funcionar)
	        meuCarro.acelerar();
	        
	        // 2. Ligando o carro
	        meuCarro.ligar();
	        
	        // 3. Tentando ligar de novo (não deve funcionar)
	        meuCarro.ligar();
	        
	        // 4. Acelerando
	        meuCarro.acelerar();
	        
	        // 5. Freando
	        meuCarro.frear();
	        
	        // 6. Buzinando
	        meuCarro.buzinar();
	        
	        // 7. Desligando o carro
	        meuCarro.desligar();
	        
	        // 8. Tentando desligar de novo (não deve funcionar)
	        meuCarro.desligar();
	        
	        System.out.println("\n--- Status Final do Carro ---");
	        System.out.println("Status: " + (meuCarro.ligado ? "Ligado" : "Desligado"));
	        System.out.println("--------------------------------");
	    }
	}

