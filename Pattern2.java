import java.util.Scanner;
class Pattern2
{
 public static void pattern(int num)
 {
  for(int i=0;i<num;i++)
  {
   for(int j=0;j<=i;j++)
   {
    System.out.print("* ");
   }
  System.out.println();
  }
}
public static void main(String[] args)
{
 Scanner sc=new Scanner(System.in);
 int num=sc.nextInt();
 pattern(num);
 sc.close();
}
}