package stringReversetesting;

public class StringReverse 
{
	public static void main(String[] args) 
	{
		//#empower
		
		String input = "a1b2c3d4";
		String output = "abbdcfdh";
		String op= "";
		
		char[] charArray = input.toCharArray();
		for (int i = 0; i < charArray.length; i++)
				{
					if (Character.isDigit(charArray[i]))
					{
						
					int currentposition = Integer.valueOf(String.valueOf(charArray[i])); // current digit
					int previousposition = (int)charArray[i-1];
					int add = currentposition + previousposition;
					
					char newchar = (char)add;
					
					 op =  op + newchar;
					 System.out.print("if loop : ");
					 System.out.println(op);
					
					}
					else
					{
						op = op+charArray[i];
						System.out.print("else loop : ");
						System.out.println(op);
					}
				}
		System.out.print("final op : ");
		System.out.println(op);
		
		
	}
		
}

