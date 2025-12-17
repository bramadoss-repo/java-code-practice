public class StringCompression {
    public static void main(String[] args) {
        String compress = "aabcccccaaa";
        System.out.println(compressString(compress));
    }

    private static String compressString(String s)
    {
        if(s == null || s.length() <=1) return "";
        StringBuilder compStr = new StringBuilder();
        int count = 1;
        for(int i = 1; i < s.length(); i++)
        {
            if(s.charAt(i) == s.charAt(i-1))
            {
                count++;
            }else{
                compStr.append(s.charAt(i-1)).append(count);
                count = 1;
            }
        }
        compStr.append(s.charAt(s.length()-1)).append(count);
        return compStr.length() < s.length() ? compStr.toString() : s;
    }
}
