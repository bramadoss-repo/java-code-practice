public class StringBackSpaceCompare {
    public static void main(String[] args) {

String s = "ab##";
String t = "c#d#";
        System.out.println(strBuild(s).equals(strBuild(t)));


        }

        private static String strBuild(String s)
        {
            StringBuilder sb1 = new StringBuilder();
            for(int i = 0; i < s.length(); i++)
            {
                if(s.charAt(i) == '#')
                {
                    sb1.deleteCharAt(sb1.length()-1);
                }else{
                    sb1.append(s.charAt(i));
                }

            }
            return sb1.toString();
        }
    }

