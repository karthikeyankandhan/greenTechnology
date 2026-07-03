package stringReversetesting;

import java.util.Iterator;

public class decompression {
	
	public static void main(String[] args) {
		
		String input = "a1b2c3d4";
		String output ="";
		//Expected output = abbcccddd
		
		char[] charArray = input.toCharArray();
		
		for (int i = 0; i < charArray.length; i++) {
			String concat_Number ="";
			
			if (Character.isDigit(charArray[i])){
				
				
				
				while (i<charArray.length && Character.isDigit(charArray[i])	)
				{
					concat_Number += charArray[i];
					i++;
					
				}
				
				int digit = Integer.valueOf(concat_Number);
				
				for (int j = 0; j < digit; j++) {
					
					output += charArray[i- concat_Number.length()-1];
					
				}				
			
				i--;
			}
			
			
			System.out.println(output);
		}
	}

}
