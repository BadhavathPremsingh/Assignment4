class Palindrome
{
 public static void main(String[] args)
 {
  int num=121,rem=0,rev=0;
  int num1=num;
  while(num1>0)
  {
   rem=num1%10;
   rev=rev*10+rem;
   num1/=10;

   }
   if(rev==num)
   {
    System.out.println(num+" is a palindrome");
   }
  }
}