import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class NoOfEqualCountStrings {

    public static void main(String[] args) {
        String s = "aaabcbbcc";
        int count = 3;
        System.out.println("Number of valid substrings: " + equalCountSubstrings(s, count));
    }
    public static int equalCountSubstrings(String s, int count) {
        if(s == null || s.length() == 0 || count < 1)
        {return 0;}
        int res = 0, n = s.length();
        Set<Character> mxUnique = new HashSet<>();
        for(char c : s.toCharArray())
        {
            mxUnique.add(c);
        }
        for(int unique = 1; unique <= mxUnique.size(); unique++)
        {
            int[] cnt = new int[26];
            int len = count * unique;
            int hasCount = 0;
            for(int i = 0; i < n; i++)
            {

                if(++cnt[s.charAt(i) - 'a'] == count)
                {
                    hasCount++;
                }
                if(i >= len && --cnt[s.charAt(i-len)-'a'] == count - 1)
                {
                    hasCount--;
                }

                if(hasCount == unique)
                {
                    res++;
                }

            }
        }

        return res;

    }

}
