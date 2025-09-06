import java.util.Scanner;

class Armstrong 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int num = sc.nextInt();
		sc.close();
		
		System.out.println(isArmstrong(num));
	}
	static boolean isArmstrong(int num)
	{
		int temp = num;
		int armstrong = 0;
		while(temp>0)
		{
			int ld = temp%10;
			temp /=10;
			
			armstrong += ld*ld*ld;
		}
		
		return num == armstrong;
		
	}
}
