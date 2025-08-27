package controller;

import java.io.*;

public class KillController {
	String so;

	public KillController() {
		super();
	}

	public void os() {
		String os = System.getProperty("os.name");
		so = os;
		System.out.println("OS: " + os + ". ");
	}

	public void listProcess() {
		String proc;
		if (so.contains("Windows")) {
			proc = "TASKLIST /FO TABLE";
		} else {
			proc = "ps -ef";
		}
		String[] procArr = proc.split(" ");
		try {
			Process p = Runtime.getRuntime().exec(procArr);
			InputStream fluxo = p.getInputStream();
			InputStreamReader leitor = new InputStreamReader(fluxo);
			BufferedReader buffer = new BufferedReader(leitor);
			String linha = buffer.readLine();
			while (linha != null) {
				System.out.println(linha);
				linha = buffer.readLine();
			}
			buffer.close();
			leitor.close();
			fluxo.close();
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
	}
	
	public void callProcess(String proc) {
		String[] procArr = proc.split(" ");
		try {
			Runtime.getRuntime().exec(procArr);
		} catch (Exception e) {
			String msg = e.getMessage();
			if (msg.contains("740")) {
				StringBuffer buffer = new StringBuffer();
				buffer.append("cmd /c ");
				buffer.append(" ");
				buffer.append(proc);
				try {
					String[] procArrCred = buffer.toString().split(" ");
					Runtime.getRuntime().exec(procArrCred);
				} catch (Exception e1) {
					System.err.println(e1.getMessage());
				}
			} else {
				System.err.println(msg);
			}
		}
	} 
	
	public void killProcess (String valor) {
		StringBuffer buffer = new StringBuffer();
		int pid = 0;
		String cmdPid, cmdNome;
		
		if (so.contains("Windows")) {
			cmdPid = "TASKKILL /PID";
			cmdNome = "TASKKILL /IM";
		} else {
			cmdPid = "kill -9";
			cmdNome = "pkill -f";
		}
		
		try {
			pid = Integer.parseInt(valor);
			buffer.append(cmdPid);
			buffer.append(" ");
			buffer.append(pid);
		} catch (Exception e) {
			buffer.append(cmdNome);
			buffer.append(" ");
			buffer.append(valor);
		}
		String matar = buffer.toString();
		callProcess(matar);
		
		System.out.println("Tarefa finalizada com sucesso!");
	}
}