public class FactorialSolution {
    public static void main(String[] args) {
        FactorialSolution obj = new FactorialSolution();
        int n = 5;
        System.out.println(obj.factorialIterative(5));
        System.out.println(obj.factRecurssive(7));

    }
private long factorialIterative(int n)
{
     long factorial = 1;

     for(int i = 1; i<= n;i++)
     {
         factorial = factorial*i;
     }
    return factorial;
}

private long factRecurssive(int n)
{
    if(n == 0)
      return 1;
    else
        return n*(factRecurssive(n-1));
}
}
