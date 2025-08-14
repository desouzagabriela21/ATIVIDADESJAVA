package Projeto;
import java.util.*;

import Classes.Pessoa;

public class HelloWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Hello Word");
		
		Scanner scanner = new Scanner(System.in);
		
		Pessoa p1 = new Pessoa("Gabi", 21);
		
		System.out.println("Nome: "+p1.getNome());
		System.out.println("Idade: "+p1.getIdade());

	}
}
