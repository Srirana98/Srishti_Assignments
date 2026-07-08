package assignmentLoops;

public class SumOfDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=4567;
		int sum=0;
		while (num!=0)
		{
			int digit=num%10;
			sum=sum+digit;
			num=num/10;
			}
			System.out.println("Sum of digits = " +sum);
			}


	}


