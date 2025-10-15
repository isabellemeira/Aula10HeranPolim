package Aula10HeranPoli;

public class PrincipalPC {

import java.util.ArrayList;

import HerancaP.PessoaFJ;
import HerancaP.PessoaFisica;
import HerancaP.PessoaJuridica;

public static void main(String[] args) {

		  ArrayList<Funcionario> listaDeFuncionarios = new ArrayList<>();

		  listaDeFuncionarios.add( new Jornada(1, "Ana Silva", "11987654321", 101, "Rua A, 123", 25.0, 160) );
		  listaDeFuncionarios.add( new Horista(2, "Carlos Pereira", "11912345678", 102, "Av. B, 456", 120.0, 20) );
		  listaDeFuncionarios.add( new PessoaJuridica(3, "Consultoria XYZ", "1133334444", 901, "Rua C, 789", 8000.0, 800.0) );
		        
		        System.out.println("--- PROCESSANDO FOLHA DE PAGAMENTO ---");
		        System.out.println("======================================\n");
		  
		        for (Funcionario f : listaDeFuncionarios) {
		            
		            f.calculaSalario();
		            
		            System.out.println("--------------------------------------");
		        }
		    }