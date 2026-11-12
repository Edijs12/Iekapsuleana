package javaBean;

import java.util.Random;
import java.util.regex.Pattern;

import javax.swing.JOptionPane;

public class Metodes {
	static String virknesParbaude(String zinojums, String noklusejums) {
		String virkne;
		do {
			virkne = JOptionPane.showInputDialog(zinojums, noklusejums);
			if(virkne == null)
				return null;
			
			virkne = virkne.trim();
		}while(!Pattern.matches("^[\\p{L} ]+$", virkne));
		
		return virkne;
	}

	static String burtCiparuParbaude(String zinojums, String noklusejums) {
		String virkne;
		do {
			virkne = JOptionPane.showInputDialog(zinojums, noklusejums);
			if(virkne == null)
				return null;
			
			virkne = virkne.trim();
		}while(!Pattern.matches("^[0-9]{6}-[0-9]{5}$", virkne));
		
		return virkne;
	}
	static String talrunaParbaude(String zinojums, String noklusejums) {
		String virkne;
		do {
			virkne = JOptionPane.showInputDialog(zinojums, noklusejums);
			if(virkne == null)
				return null;
			
			virkne = virkne.trim();
		}while(!Pattern.matches("^[2, 6]{1}[0-9]{7}$", virkne));
		
		return virkne;
		
	}
	static String generetNr(String zinojums, String noklusejums) {
		Random r = new Random();
		int min = 65, max = 90, skaits = 5, randSk;
		StringBuilder sb = new StringBuilder(skaits);
		for(int i = 0; i<skaits; i++) {
			randSk = r.nextInt(max-min)+min;
			sb.append((char) randSk);
			
		}
		String aplNr = sb.toString();
		JOptionPane.showMessageDialog(null,
				"Piešķirts apliecības nr: "
				+aplNr,
				"Paziņojums",
				JOptionPane.INFORMATION_MESSAGE);
		return aplNr;
	}
	static int meklet(Students[] studentaMasivs, String aplNr) {
		for(int i=0; i<studentaMasivs.length; i++) {
			if(studentaMasivs[i] != null && studentaMasivs[i].dabutAplNr().equalsIgnoreCase(aplNr)) {
				return i;
			}
		}
		
		JOptionPane.showMessageDialog(null,
				"Students ar apliecības Nr: "+aplNr+" netika atrasts!",
				"Brīdinājums",
				JOptionPane.WARNING_MESSAGE);
		return -1;
	}
}
	


