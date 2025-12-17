public class AlienCodeStringProblem {
    public static void main(String[] args) {
        String aCode = "999999";
        int divideBy = 3;
        System.out.println(numberOfDiviableSubArrays(aCode,divideBy));

    }

    static int numberOfDiviableSubArrays(String alienCode , int byNum)
    {

        if (alienCode == null ) {
            return 0;
        }

        int count = 0;
        int n = alienCode.length();  //456

        for(int i = 0; i < n;i++)
        {
            for(int j = i+1; j <= n ; j++)
            {
                String sb = alienCode.substring(i,j);
                Integer value = Integer.parseInt(sb);

                if(value%byNum == 0)
                {
                    count++;
                }
            }
        }

        return count;
    }

}
