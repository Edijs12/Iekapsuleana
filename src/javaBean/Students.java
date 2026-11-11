package javaBean;

import java.io.Serializable;

public class Students implements Serializable {
	private static final long serialVersionUID = 6766353611620698595L;
	private String vards, uzvards,
	persKods, talr, studProg, aplNr;
	private int kurss = 1;
	private boolean valstsFin = false, sanemStip = false;
	
	public Students() {}
	
	public String dabutVards() {
		return vards;
	}
	public String dabutUzvards() {
		return uzvards;
	}
	public String dabutpersKodu() {
		return persKods;
	}
	public String dabutTalr() {
		return talr;
	}
	public String dabutstudProg() {
		return studProg;
	}
	public String dabutAplNr() {
		return aplNr;
	}
	
	public int dabutKurss() {
		return kurss;
	}
	
	public boolean IrValstsFin() {
		return valstsFin;
	}
	public boolean IrSanemStip() {
		return sanemStip;
	}
	
	
	
	public void IestatitVards(String vards) {
		this.vards = vards;;
	}
	public void IestatitUzvards(String uzvards) {
		this.uzvards = uzvards;
	}
	public void IestatitpersKodu(String persKods) {
		this.persKods = persKods;
	}
	public void IestatitTalr(String talr) {
		this.talr = talr;
	}
	public void IestatitstudProg(String studProg) {
		this.studProg = studProg;
	}
	public void IestaitAplNr(String aplNr) {
		this.aplNr = aplNr;
	}
	
	public void IestatitKurss(int kurss) {
		this.kurss = kurss;
	}
	
	public void IIestatitValstsFin(boolean valstsFin) {
		this.valstsFin = valstsFin;
	}
	public void IestatitSanemStip(boolean sanemStip) {
		this.sanemStip = sanemStip;
	}
	
	// Prieks kārtošanas vēlāk ieviesīsim metodi

}
