package Construtores;

public class ConstrutoresCarro {
	public static void main(String[] args) {
		
	Carro carro1 = new Carro ("JJK-8909", 2893 );
	Carro carro2 = new Carro ("AKS-0238", 1289);
	Carro carro3 = new Carro ("OED-8957", 5747);
	
	System.out.println(carro1.getPlaca());
	System.out.println(carro2.getNumChassi());
	System.out.println(carro3.getPlaca() + " " + carro3.getNumChassi());
}

}