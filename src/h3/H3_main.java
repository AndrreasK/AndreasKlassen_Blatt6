package h3;

public class H3_main {

	public static void main(String[] args) {
		
		int[] a = {1, 2, 3};
		int[] b = {1, 2, 4};
		int[] c = {1, 3, 2};
		int[] d = {1, 2};
		int[] e = {1, 2, 3};
		int[] f = {1, 1, 2};
		
		System.out.println("compareArraysVal(a, c): " + compareArraysVal(a, c));
		System.out.println("compareArraysVal(a, e): " + compareArraysVal(a, e));
		System.out.println("compareArraysVal(c, e): " + compareArraysVal(c, e));
		System.out.println("compareArraysVal(a, b): " + compareArraysVal(a, b));
		System.out.println("compareArraysVal(a, d): " + compareArraysVal(a, d));
		System.out.println("compareArraysVal(a, f): " + compareArraysVal(a, f));
	}
	
	public static boolean compareArraysVal(int[] a, int[] b) {
		if (a.length != b.length) {
			return false;
		}
		
		for (int i = 0; i < a.length; i++) {
			int value = a[i];
			
			if (countValue(a, value) != countValue(b, value)) {
				return false;
			}
		}
		
		return true;
	}
	public static int countValue(int[] array, int value) {
		int count = 0;
		
		for (int x : array) {
			if (x == value) {
				count++;
				
			}
		}
		
		return count;
	}
}
