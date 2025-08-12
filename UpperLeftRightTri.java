
import java.util.Scanner;
public class UpperLeftRightTri {
	public static void pattern(int size)
	{
		for(int i=1;i<=size;i++)
		{
			 for(int j=1;j<=size-i;j++)
			 {
				 System.out.print("-");
			 }
			 for(int k=1;k<=2*i;k++)
			 {
				 System.out.print("*");
			 }
			 for(int l=1;l<=size-i;l++)
			 {
				 System.out.print("-");
			 }
			 System.out.println();
		}
		for(int i=1;i<=size;i++)
		{
			 for(int j=1;j<=size-i;j++)
			 {
				 System.out.print("-");
			 }
			 for(int k=1;k<=2*i;k++)
			 {
				 System.out.print("*");
			 }
			 for(int l=1;l<=size-i;l++)
			 {
				 System.out.print("-");
			 }
			
					 for(int j=1;j<=size-i;j++)
					 {
						 System.out.print("-");
					 }
					 for(int k=1;k<=2*i;k++)
					 {
						 System.out.print("*");
					 }
					 for(int l=1;l<=size-i;l++)
					 {
						 System.out.print("-");
					 }
			 System.out.println();
		}
	}
	public static void main(String[] args)
	 {
		 Scanner sc=new Scanner(System.in);
		 int size=sc.nextInt();
		 pattern(size);
		 sc.close();
				 
	 }


}
