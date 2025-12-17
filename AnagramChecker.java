import java.util.HashMap;

public class AnagramChecker {
    public static void main(String[] args) {
        String str1 = "listen";
        String str2 = "silenT";

        if (areAnagrams(str1, str2)) {
            System.out.println("\"" + str1 + "\" and \"" + str2 + "\" are anagrams.");
        } else {
            System.out.println("\"" + str1 + "\" and \"" + str2 + "\" are not anagrams.");
        }


        String str11 = "geeks";
        String str12 = "eggkf";
        int k = 1;  // Allowed character modifications

        if (areKthAnagrams(str11, str12, k)) {
            System.out.println("\"" + str11 + "\" and \"" + str12 + "\" are k-anagrams with k = " + k + ".");
        } else {
            System.out.println("\"" + str11 + "\" and \"" + str12 + "\" are not k-anagrams.");
        }
    }

    public static boolean areAnagrams(String str1, String str2) {

        if (str1 == null || str2 == null)
            return false;
        str1 = str1.replace("\\s+", "").toLowerCase();
        str2 = str2.replace("\\s+", "").toLowerCase();
        if(str1.length() != str2.length())
            return false;
        int[] count = new int[26];

        for(char c : str1.toCharArray())
        {
          count[c-'a']++;
        }

        for(char c : str2.toCharArray())
        {
            count[c-'a']--;
            if(count[c-'a'] < 0)
                return false;
        }

        return true;

    }

    public static boolean areKthAnagrams(String str1, String str2, int k) {

        if (str1 == null || str2 == null)
            return false;
        str1 = str1.replace("\\s+", "").toLowerCase();
        str2 = str2.replace("\\s+", "").toLowerCase();
        if(str1.length() != str2.length())
            return false;
        HashMap<Character, Integer> charCount = new HashMap<>();

        for(char c : str1.toCharArray())
        {
            charCount.put(c, charCount.getOrDefault(c,0)+1);
        }
        int output = 0;
        for(char c : str2.toCharArray())
        {
            if(charCount.containsKey(c)){
            charCount.put(c, charCount.get(c) - 1);
            }else{
            output++;
            }
        }

        for(int count:charCount.values())
        {
            if(count > 0)
            {
                output+=count;
            }
        }

        return output <=k;

    }
}