import java.util.HashSet;

public class CheckPangramString {

    public static boolean checkPangram(String s) {
       HashSet<Character> charSet = new HashSet<>();
       s = s.toLowerCase();
        for (char c:s. toCharArray()) {
           if(c >='a' && c <= 'z')
               charSet.add(c);
                }

        return charSet.size() == 26;
    }

    public static void main(String[] args) {
        String s = "The quick brown fox jumps over the lazy dog";
        System.out.println(checkPangram(s) ? "true" : "false");
    }
}