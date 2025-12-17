public class CheckIsPalindrome {
    static long x =1010101;
    public static void main(String[] arg)
    {
        boolean check = isPalindrome(x);
        System.out.println(check);
    }

    static boolean isPalindrome(long x)
    {
      if(x<0) return false;
      long reverse = 0, temp = x;
      while(temp!=0)
        {
            int digit = (int) (temp%10);
            reverse = reverse*10+digit;
            temp /= 10;
        }
        return (reverse ==x);
    }

}
