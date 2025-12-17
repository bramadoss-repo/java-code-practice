import java.util.HashMap;

public class ReverseString {
    public static void main(String[] args) {
        System.out.println(reverseString("Greeks"));
        System.out.println(firstNonRepeating("swiss"));
        System.out.println(compressString("aabcccccaaa"));
    }

    static String reverseString(String str) {
        String res = "";

        for (char c : str.toCharArray()) {
            res = c + res;
        }

        return res;
    }

    static Character firstNonRepeating(String str)
    {
        HashMap<Character, Integer> hm = new HashMap<>();

        for(char c:str.toCharArray())
        {
            hm.put(c,hm.getOrDefault(c,0)+1);

        }
        for(char c:str.toCharArray()) {
            if (hm.get(c) == 1) {
                return c;
            }
        }
    return null;

    }

    static String compressString(String str) {

        StringBuilder compressed = new StringBuilder();
        int count = 1;
        for(int i = 1 ; i < str.length();i++)
        {
            if(str.charAt(i) == str.charAt(i-1))
            {
                count++;
            }else {
                compressed.append(str.charAt(i-1)).append(count);
                count =1;
            }
        }
        compressed.append(str.charAt(str.length()-1)).append(count);
        return compressed.length() < str.length()? compressed.toString():str;
    }
}