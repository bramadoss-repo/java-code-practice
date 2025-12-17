class MultiplyTwoNumbersString {
  /*  public String multiply(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) {
            return "0";
        }

        StringBuilder firstNumber = new StringBuilder(num1);
        StringBuilder secondNumber = new StringBuilder(num2);

        // Reverse both the numbers.
        firstNumber.reverse();
        secondNumber.reverse();

        // To store the multiplication result of each digit of secondNumber with firstNumber.
        int N = firstNumber.length() + secondNumber.length();
        StringBuilder answer = new StringBuilder();
        for (int i = 0; i < N; ++i) {
            answer.append(0);
        }

        for (int place2 = 0; place2 < secondNumber.length(); place2++) {
            int digit2 = secondNumber.charAt(place2) - '0';

            // For each digit in secondNumber multiply the digit by all digits in firstNumber.
            for (int place1 = 0; place1 < firstNumber.length(); place1++) {
                int digit1 = firstNumber.charAt(place1) - '0';

                // The number of zeros from multiplying to digits depends on the
                // place of digit2 in secondNumber and the place of the digit1 in firstNumber.
                int currentPos = place1 + place2;

                // The digit currently at position currentPos in the answer string
                // is carried over and summed with the current result.
                int carry = answer.charAt(currentPos) - '0';
                int multiplication = digit1 * digit2 + carry;

                // Set the ones place of the multiplication result.
                answer.setCharAt(
                    currentPos,
                    (char) ((multiplication % 10) + '0')
                );

                // Carry the tens place of the multiplication result by
                // adding it to the next position in the answer array.
                int value =
                    (answer.charAt(currentPos + 1) - '0') + multiplication / 10;
                answer.setCharAt(currentPos + 1, (char) (value + '0'));
            }
        }

        // Pop excess 0 from the rear of answer.
        if (answer.charAt(answer.length() - 1) == '0') {
            answer.deleteCharAt(answer.length() - 1);
        }

        answer.reverse();
        return answer.toString();
    }
}*/
 public static void main(String[] args)
 {
     System.out.println(multiply("123","456"));
 }

    public static String multiply(String num1, String num2) {
        if(num1.equals("0") || num2.equals("0"))
        {
            return "0"  ;
        }

        StringBuilder fNum = new StringBuilder(num1);
        StringBuilder sNum = new StringBuilder(num2);

        fNum.reverse();
        sNum.reverse();
        //321
        //654

        int N = fNum.length()+sNum.length();
        StringBuilder ans = new StringBuilder();
        for(int n=0;n<N;++n)
        {
            ans.append(0);
        }

        for(int i=0;i<sNum.length();i++)
        {
           int digit2 = sNum.charAt(i) - '0';

           for(int j =0;j<fNum.length();j++)
           {
               int digit1 = fNum.charAt(j) - '0';

               int currpos = i+j;
               int carry = ans.charAt(currpos) - '0';
               int multi = (digit1*digit2)+carry;

               ans.setCharAt(currpos, (char) ((multi % 10) + '0'));
               int value = (ans.charAt(currpos+1) - '0' + multi/10);
               ans.setCharAt((currpos+1),(char)(value + '0'));


           }
        }


        if(ans.charAt(ans.length()-1) == '0')
        {
            ans.deleteCharAt(ans.length()-1);
        }
        ans.reverse();
        return ans.toString();
    }
}