import java.util.Scanner;

class SumOfDigits 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int num = sc.nextInt();
		sc.close();
		
		System.out.println(getSumOfDigits(num));
	}
	
	static int getSumOfDigits(int num)
	{
		int sum = 0;
		while (num>0)
		{
			int ld = num%10;
			sum += ld;
			num = num/10;
		}
		
		return sum;
	}
}
