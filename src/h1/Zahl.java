package h1;

public class Zahl {
	// Öffentliche Attribute
	public boolean even;
	public boolean small;
	public boolean positive;
	public int num;
	
	public void setEven() {
		even = (num % 2 == 0);
	}
	public void setSmall() {
		small = (num < 100);
	}
	public void setPositive() {
		positive = (num > 0);
	}
	
	
}
