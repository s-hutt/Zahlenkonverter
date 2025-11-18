import java.util.Scanner;

public class Zahlenkonverter {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Geben Sie eine Dezimalzahl ein, die konvertiert werden soll.");
		System.out.println();
		System.out.println("Dezimal:");
		String s = scanner.nextLine();
		scanner.close();
		
		//Process for binary
		System.out.println();
		System.out.println("Binär:");
		try {
			OutputBinary(decimalToBinary(s));
		} 
		catch (NumberFormatException e) {
			System.err.println("Die Konvertierung ist fehlgeschlagen. Stellen Sie sicher, dass der String eine gültige Zahl enthält.");
		}
		System.out.println();
		
		//Process for hexadecimal
		System.out.println();
		System.out.println("Hexadezimal:");
		try {
			OutputHexadecimal(decimalToBinary(s));
		} 
		catch (NumberFormatException e) {
			System.err.println("Die Konvertierung ist fehlgeschlagen. Stellen Sie sicher, dass der String eine gültige Zahl enthält.");
		}
		System.out.println();
		
		//Process for octal
		System.out.println();
		System.out.println("Oktal:");
		try {
			OutputOctal(decimalToBinary(s));
		} 
		catch (NumberFormatException e) {
			System.err.println("Die Konvertierung ist fehlgeschlagen. Stellen Sie sicher, dass der String eine gültige Zahl enthält.");
		}
		System.out.println();
	}
	
	public static int[] decimalToBinary(String a) {
		int numberAsInt = Integer.parseInt(a);
		int[] tempArray = new int[1000];
		for(int i = 0; i < 1000; i++) {
			tempArray[i] = 2;
		}
		/*
		 * Initialization of the Array with the random number 2
		 */
		int acc = 0;
		while (numberAsInt != 1) {
			tempArray[acc] = numberAsInt % 2;
			numberAsInt = numberAsInt / 2;
			acc++;
		}
		tempArray[acc] = 1;
		return tempArray;
	}
	
	public static void OutputBinary(int[] x) {
		int count = 0;
		while(x[count] != 2) {
			count++;
		}
		count--;
		/*
		 * Set the pointer count at the beginning of the binary number 
		 */
		while (count >= 0) {
			System.out.print(x[count]);
			count--;
		}
	}
	
	public static void OutputHexadecimal(int[] y) {
		int count = 0;
		while(y[count] != 2) {
			count++;
		}
		count--;
		/*
		 * Set the pointer count at the beginning of the binary number 
		 */
		char[] index0ToF = {'0','1','2','3','4','5','6','7','8','9','A','B','C','D','E','F'};
		while(((count+1) % 4) != 0) {
			y[count+1] = 0;
			count++;
		}
		/*
		 * Fill up of the binary number
		 */
		while(count > 0) {
			int partialResult = 0;
			for(int i = 0; i < 4; i++) {
				double tempPartialResult = y[count]*(Math.pow(2,(3-i)));
				int tempPartialResultInt = (int) tempPartialResult;
				partialResult = partialResult + tempPartialResultInt;
				count--;
			}
			/*
			 * Calculation of the individual hexadecimal digits 
			 */
			System.out.print(index0ToF[partialResult]);
		}
		/*
		 * Output of every single hexadecimal digit
		 */
	}
	
	public static void OutputOctal(int[] y) {
		int count = 0;
		while(y[count] != 2) {
			count++;
		}
		count--;
		/*
		 * Set the pointer count at the beginning of the binary number 
		 */
		char[] index0To7 = {'0','1','2','3','4','5','6','7'};
		while(((count+1) % 3) != 0) {
			y[count+1] = 0;
			count++;
		}
		/*
		 * Fill up of the binary number
		 */
		while(count > 0) {
			int partialResult = 0;
			for(int i = 0; i < 3; i++) {
				double tempPartialResult = y[count]*(Math.pow(2,(2-i)));
				int tempPartialResultInt = (int) tempPartialResult;
				partialResult = partialResult + tempPartialResultInt;
				count--;
			}
			/*
			 * Calculation of the individual hexadecimal digits 
			 */
			System.out.print(index0To7[partialResult]);
		}
		/*
		 * Output of every single hexadecimal digit
		 */
	}
}
