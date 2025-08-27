package view;

import controller.KillController;
import java.util.*;

public class Principal {
	
	public static void main(String args[]) {
		KillController kCont = new KillController();
		Scanner ler = new Scanner(System.in);
		
		kCont.os();
		kCont.listProcess();
		System.out.println("Insira o nome ou o Pid da tarefa a finalizar: ");
		String valor = ler.nextLine();
		
		kCont.killProcess(valor);
		
		ler.close();
	}
}
