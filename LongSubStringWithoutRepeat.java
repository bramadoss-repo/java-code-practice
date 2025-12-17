import java.util.HashMap;
import java.util.HashSet;

public class LongSubStringWithoutRepeat {
    public static void main(String[] args) {
        String input = "abcdabcbb";
        int result = findLongestSubString(input);
        System.out.println("Length of Longest Substring Without Repeating Characters: " + result);

    }

    private static int findLongestSubString(String str) {
        if (str == null || str.isEmpty())
            return 0;


    //HashSet<Character> charSet = new HashSet<>();
        HashMap<Character, Integer> hashMap = new HashMap();
    int maxLength = 0, start = 0;

    for(int end = 0;end < str.length(); end++)
    {
        char currentChar = str.charAt(end);
        if(hashMap.containsKey(currentChar))
        {
           start = Math.max(maxLength , hashMap.get(currentChar)+1);
        }

        hashMap.put(currentChar,end); //abc
        maxLength = Math.max(maxLength , end-start+1); //3
    }

    return maxLength;
}

}
