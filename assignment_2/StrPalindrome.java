import java.util.Scanner;

class StrPalindrome 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String str = sc.nextLine();
		sc.close();
		
		System.out.println(isPalindrome(str));
	}
	
	static boolean isPalindrome(String str)
	{
		str = str.toLowerCase();
		String revStr = "";
		for (int i=str.length()-1 ;i>=0; i-- )
		{
			revStr += str.charAt(i);
		}
		
		return str.equals(revStr);
	}
}
