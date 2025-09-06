import java.util.Scanner;

class Reverse 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int num = sc.nextInt();
		sc.close();
		System.out.println(getRevNum(num,0));
	}
	
	static int getRevNum(int num, int rev )
	{
		if (num==0) return rev;
		
		int ld = num%10;
		rev =rev*10+ld;
		
		return getRevNum(num/10,rev);
	}
}
