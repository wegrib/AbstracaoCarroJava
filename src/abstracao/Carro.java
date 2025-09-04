package abstracao;

//classe carro
public class Carro {

	    // Atributos
	    String cor;
	    String modelo;
	    double capacidadeTanque;
	    boolean ligado; // Para controlar o estado do carro

	    // Construtor: usado para criar um novo carro
	    public Carro(String cor, String modelo, double capacidadeTanque) {
	        this.cor = cor;
	        this.modelo = modelo;
	        this.capacidadeTanque = capacidadeTanque;
	        this.ligado = false; // O carro começa desligado por padrão
	    }

	    // Métodos
	    public void ligar() {
	        if (!this.ligado) {// se o carro não estiver ligado
	            this.ligado = true;//ligar o carro
	            System.out.println("O carro " + this.modelo + " foi ligado.");
	        } else {
	            System.out.println("O carro " + this.modelo + " já está ligado.");
	        }
	    }

	    public void desligar() {
	        if (this.ligado) {
	            this.ligado = false;// comanda desligar o carro
	            System.out.println("O carro " + this.modelo + " foi desligado.");
	        } else {
	            System.out.println("O carro " + this.modelo + " já está desligado.");
	        }
	    }

	    public void acelerar() {
	        if (this.ligado) {// verifica se esta ligado antes de acelerar
	            System.out.println("O carro " + this.modelo + " está acelerando.");
	        } else {
	            System.out.println("Não é possível acelerar. O carro está desligado.");
	        }
	    }

	    public void frear() {
	        if (this.ligado) {
	            System.out.println("O carro " + this.modelo + " está freando.");
	        } else {
	            System.out.println("Não é possível frear. O carro está desligado.");
	        }
	    }

	    public void buzinar() {
	        System.out.println("O carro " + this.modelo + " está buzinando: Biiiiiip!");
	    }
	}

