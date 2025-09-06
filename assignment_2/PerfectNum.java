import java.util.Scanner;

class PerfectNum 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int num = sc.nextInt();
		sc.close();
		
		System.out.println(isPerfectNum(num));

		
	}
	
	static boolean isPerfectNum(int num)
	{
		if (num <= 1) return false;
		
		int sumOfDivisiors = 1;
		
		for (int i=2; i<=num/2 ; i++)
		{
			if (num % i == 0)
			{
				sumOfDivisiors += i;
			}
		}
		
		return num == sumOfDivisiors;
	}
}

