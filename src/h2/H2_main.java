package h2;
import java.util.Arrays;

public class H2_main {

	public static void main(String[] args) {
		int[] a = {2, 7, 1, 9};
		int[] b = {2, 7, 1, 9};
		int s = 3;
		int e = 2;
		System.out.println(Arrays.toString(change(a, b, s, e)));
		
		
	}
	
	public static int[] change(int[] a, int[] b, int start, int end) {
		if(end <= start) 
			return new int[0];
		
		
		if(Arrays.compare(a, b) != 0) {
			int[] r = a;
			return r; // Muss ja ein neu erstelltes sein
		}
		
		Arrays.sort(a);
		return Arrays.copyOfRange(a, start, end);
	}

}
