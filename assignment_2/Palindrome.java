import java.util.Scanner;

class Palindrome 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int num = sc.nextInt();
		sc.close();
		
		System.out.println(isPalindrome(num));
	}
	
	static boolean isPalindrome(int num)
	{
		int temp = num;
		int rev = 0;
			
		while (temp > 0)
		{
			int ld = temp % 10 ;
			temp = temp/10;
			rev = rev *10 +ld;
			
		}
		
		return rev == num;
		
	}
}
