import java.util.*;
class Pattern3
{
  public static void pattern(int num1,int num2)
  {
   for(int i=1;i<=num1;i++)
   {
    for(int j=1;j<=i;j++)
    {
      System.out.print(num2+" ");
      num2++;
    }
   System.out.println();
  }
 }
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
 int num1=sc.nextInt();
 int num2=sc.nextInt();
 pattern(num1,num2);
 sc.close();
}
}