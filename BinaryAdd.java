import java.math.BigInteger;

public class BinaryAdd {

    public static void main(String[] args){
            String str1 = "11";
            String str2 = "1";

       System.out.println(addBinary(str1, str2));
    }
       public static String addBinary(String a, String b) {
            BigInteger x = new BigInteger(a, 2);
            BigInteger y = new BigInteger(b, 2);
            BigInteger zero = new BigInteger("0", 2);
            BigInteger carry , result;
            while (y.compareTo(zero)!=0)
            {
                result = x.xor(y);
                carry = x.and(y).shiftLeft(1);
                x = result;
                y = carry;
            }

            return x.toString(2);
        }
    }

