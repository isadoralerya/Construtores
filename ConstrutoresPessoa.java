package Construtores;

public class ConstrutoresPessoa {
 public static void main(String[] args) {
	 Pessoa jogador1 = new Pessoa ("CR7", 40);
	 Pessoa jogador2 = new Pessoa ("Messi", 36);
	 Pessoa jogador3 = new Pessoa ("Neymar", 35);
	
	 System.out.println(jogador1.getNome() + " " + jogador1.getIdade());
	 System.out.println(jogador2.getNome() + " " + jogador2.getIdade());
	 System.out.println(jogador3.getNome() + " " + jogador3.getIdade());
}
}
