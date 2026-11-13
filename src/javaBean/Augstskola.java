package javaBean;

import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class Augstskola {

	public static void main(String[] args) {
		String izvelne, fNosaukums = "studenti.cer";
		String[] darbibas = {
				"Jauns students",
				"Noņemt studentu", 
				"Meklēt studentu",
				"Studentu saraksts",
				"Kārtot",
				"Budžeta vietas", 
				"Stipendijas",
				"Aizvērt programmu"};
			String[] programmas = {
					"Uzņēmējdarbība un vadīšana",
					"Datorsistēmas",
					"Mehatronika", 
					"Elektrotehnoloģijau datorvadību"};
			Integer[] kurss = {1, 2, 3, 4, 5};
			String[] atbilde = {"Jā", "Nē"};
			
			// Vēlāk pieliksiet ievades datu pārbaudi veseliem skaiļiem
			
			
			int studSk = Integer.parseInt(JOptionPane.showInputDialog(null,
					"Cik studentus uzglabāsi?",
					"Studentu skaits",
					JOptionPane.INFORMATION_MESSAGE));
			if(studSk < 0)
				JOptionPane.showMessageDialog(null,
						"Ievadi Veselu skaitli",
						"Brīdinājums",
						JOptionPane.WARNING_MESSAGE);
			
			
			Students[] studentaMasivs = new Students[studSk];
			Students persona = null;
			
			
			
			
			// Vēlāk izsauksim deserilizāciju
			int indekss = 0;
			
			
			do {
				izvelne = (String) JOptionPane.showInputDialog(null,
						"Izvēlies darbību", "Izvēlne", JOptionPane.QUESTION_MESSAGE,
						null, darbibas, darbibas[0]);
				
				if(izvelne == null)
					izvelne = darbibas[darbibas.length-1];
				
				switch(izvelne) {
				case "Jauns students":
					 persona = new Students();
					 String vards = Metodes.virknesParbaude("Ievadi studenta vārdu", "Pēteris");
					 
					 if(vards == null)
						 break;
					 persona.IestatitVards(vards);
					 
					 String uzvards = Metodes.virknesParbaude("Ievadu studenta uzvārdu", "Ozols");
					 
					 if(uzvards == null)
						 break;
					 persona.IestatitUzvards(uzvards);
					 
					 String pk = Metodes.burtCiparuParbaude("Ievadi studenta personas kodu", "000000-00000");
					 
					 if(pk == null)
						 break;
					 persona.IestatitpersKodu(pk);
					 
					 
					 String talr = Metodes.talrunaParbaude("Ievadi tālruņa numuru", "28234123");
					 if(talr == null)
						 break;
					 persona.IestatitTalr(talr);
					
					 
					 String studProg = (String) JOptionPane.showInputDialog(null,
							 "Izvēlēties studiju programmu",
							 "Izvēlne",
							 JOptionPane.QUESTION_MESSAGE,
							 null,
							 programmas, programmas[0]);
					 if(studProg == null)
						 break;
					 persona.IestatitstudProg(studProg);
					 
					 persona.IestaitAplNr(Metodes.generetNr("Ievadi apliecibas numuru", "P0000000"));
					 Integer cipars = (Integer) JOptionPane.showInputDialog(null,
							 "Izvēlies kursu",
							 "Izvēlne",
							 JOptionPane.QUESTION_MESSAGE,
							 null, kurss, kurss[0]);
					 if(cipars == null)
						 break;
					 persona.IestatitKurss(cipars);
					 
					 if( JOptionPane.showInputDialog(null,
							 "Vai jāmaksā par studijām?",
							 "Valsts finansējums",
							 JOptionPane.QUESTION_MESSAGE, null,
							 atbilde, atbilde[0]).equals("Jā")){
					 persona.IestatitValstsFin(false);
					 
				}else {
					persona.IestatitValstsFin(true);
				}
					 
					 if( JOptionPane.showInputDialog(null,
							 "Vai saņem stipendiju?",
							 "Stipendija",
							 JOptionPane.QUESTION_MESSAGE, null,
							 atbilde, atbilde[0]).equals("Jā")){
					 persona.IestatitSanemStip(true);
					 
					 }else {
						 persona.IestatitSanemStip(false);
					 }
					 
					 if(indekss < studentaMasivs.length) {
					 studentaMasivs[indekss] = persona;
							 indekss++;
					 } else {
						 JOptionPane.showMessageDialog(null,
								 "Masīvā nav brīvu vietu!",
								 "Brīdinājums",
								 JOptionPane.WARNING_MESSAGE);
						 break;
					 }
							 
					 
					break;
					
				case "Noņemt studentu":
					int kuruDzest = Metodes.meklet(studentaMasivs,
							JOptionPane.showInputDialog("Ievadi apliecības Nr."));
					
					if(kuruDzest != -1) {
						studentaMasivs[kuruDzest] = null;
						JOptionPane.showMessageDialog(null,
								"Students dzēsts!",
								"Informācja",
								JOptionPane.INFORMATION_MESSAGE);;
					}
					break;
					
				case "Meklēt studentu":
					int kuruAtrast = Metodes.meklet(studentaMasivs,
							JOptionPane.showInputDialog("Ievadi apliecības Nr."));
					
					if(kuruAtrast != -1) {
						JOptionPane.showMessageDialog(null,
								"Students: "+studentaMasivs[kuruAtrast].dabutVards()+" "
								+studentaMasivs[kuruAtrast].dabutUzvards()+" "
								+"\nStudenta apliecības Nr. "+studentaMasivs[kuruAtrast].dabutAplNr()
								+"\nTālrunis: "+studentaMasivs[kuruAtrast].dabutTalr()
								+"\nPersonas k: "+studentaMasivs[kuruAtrast].dabutpersKodu()
								+"\nStudiju programma "+studentaMasivs[kuruAtrast].dabutstudProg()
								+"\nKurss: "+studentaMasivs[kuruAtrast].dabutKurss()
								+"\nValsts finansējums: "+studentaMasivs[kuruAtrast].IrValstsFin()
								+"\nStipendija: "+studentaMasivs[kuruAtrast].IrSanemStip());
					
					}
					break;
					
				case "Studentu saraksts":
					//Parādīt info ar visiem studentiem, izņemot null
					String str = "Studentu saraksts:\n"+"_".repeat(20)+"\n";
					for(int i=0; i<studentaMasivs.length; i++) {
						if(studentaMasivs[i] != null) {
						str += "Students: "+studentaMasivs[i].dabutVards()+" "
								+studentaMasivs[i].dabutUzvards()+" "
								+"\nStudenta apliecības Nr. "+studentaMasivs[i].dabutAplNr()
								+"\nTālrunis: "+studentaMasivs[i].dabutTalr()
								+"\nPersonas k: "+studentaMasivs[i].dabutpersKodu()
								+"\nStudiju programma "+studentaMasivs[i].dabutstudProg()
								+"\nKurss: "+studentaMasivs[i].dabutKurss()
								+"\nValsts finansējums: "+studentaMasivs[i].IrValstsFin()
								+"\nStipendija: "+studentaMasivs[i].IrSanemStip()
								+"\n"+"_".repeat(20)+"\n";
						}
					}
					
					JTextArea ta = new JTextArea(str, 10, 40);
					ta.setEditable(false);
					JScrollPane sp = new JScrollPane(ta);
					JOptionPane.showMessageDialog(null, sp, "Saraksts",
							JOptionPane.PLAIN_MESSAGE);
					
					break;
					
					
				case "Budžeta vietas":
					String budz = "Studentu saraksts:\n"+"_".repeat(20)+"\n";
					for(int i=0; i<studentaMasivs.length; i++) {
						if(studentaMasivs[i] != null)
						if(studentaMasivs[i].IrValstsFin() == true) {
						budz += "Students: "+studentaMasivs[i].dabutVards()+" "
								+studentaMasivs[i].dabutUzvards()+" "
								+"\nStudenta apliecības Nr. "+studentaMasivs[i].dabutAplNr()
								+"\nStudiju programma "+studentaMasivs[i].dabutstudProg()
								+"\nKurss: "+studentaMasivs[i].dabutKurss()
								+"\nValsts finansējums: "+studentaMasivs[i].IrValstsFin()
								+"\n"+"_".repeat(20)+"\n";
						}
					}
					
					JTextArea viet = new JTextArea(budz, 10, 40);
					viet.setEditable(false);
					JScrollPane lp = new JScrollPane(viet);
					JOptionPane.showMessageDialog(null, lp, "Saraksts",
							JOptionPane.PLAIN_MESSAGE);
					
					break;
					
				case "Stipendijas":
					
					break;
					
				case "Aizvērt programmu":
					JOptionPane.showMessageDialog(null,
						"Programma aizvērta!",
						"Paziņojums",
						JOptionPane.INFORMATION_MESSAGE);
					break;
					
					}
								
			}while(!izvelne.equals(darbibas[darbibas.length-1]));
		}
		
	}

