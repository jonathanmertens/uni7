package h3;

public class Mensch {
	public String name;
	public int alter;
	public int gebJahr;
	
	// Getter
	public String getName() {
		return this.name;
	}
	public int getAlter() {
		return this.alter;
	}
	public int getGebJahr() {
		return this.gebJahr;
	}
	
	// setter
	public void setName(String name) {
		this.name = name;
	}
	public void setGebJahr(int gebJahr) {
		this.gebJahr = gebJahr;
	}
	public void setAlter() {
		this.alter = 2025 - gebJahr;
	}
}
