package Construtores;

public class ConstrutoresConsulta {
	public static void main(String[] args) {
		
	
	Consulta paciente1 = new Consulta ("Amanhã");
	Consulta paciente2 = new Consulta("Douglas", "Dra. Zélia");
	Consulta paciente3 = new Consulta("Amanhã", "Marta", "Dra Solange");
	
	System.out.println(paciente1.getData());
	System.out.println(paciente2.getNomeDents());
	System.out.println(paciente3.getNomePcente());
}
}