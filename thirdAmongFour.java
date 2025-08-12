import java.util.Scanner;
import java.util.Arrays;
class ThirdAmongFour
{
 public static void thirdRank(int arr[])
 {
 Arrays.sort(arr);

   System.out.println("The third ranker is marks with:"+arr[arr.length-3]);
  
 }
public static void main(String[] args)
{
 Scanner sc=new Scanner(System.in);
 int size=sc.nextInt();
 int arr[]=new int[size];
 for(int i=0;i<size;i++)
 {
   arr[i]=sc.nextInt();
}
 thirdRank(arr);
}
}