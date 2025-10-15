package aula10HeranPoli;

public class ativAula10HP extends Funcionario {
	    
	    private double salarioHora;
	    private int horasTrabalhadas;

	   
	    public ativAula10HP(int id, String nome, String telefone, int matricula, String endereco, double salarioHora, int horasTrabalhadas) {
	        
	        super(id, nome, telefone, matricula, endereco);
	        
	        this.salarioHora = salarioHora;
	        this.horasTrabalhadas = horasTrabalhadas;
	    }

	    @Override
	    public void calculaSalario() {
	        double salarioMensal = this.salarioHora * this.horasTrabalhadas;
	        
	        System.out.println("Funcionário (Jornada): " + getNome());
	        System.out.println("Salário: R$ " + salarioMensal);
	    }
}