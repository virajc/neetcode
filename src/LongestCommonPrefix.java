public class LongestCommonPrefix {
    public static void main() {
        String[] strs = new String[]{"a","b","c"};
        System.out.println(solution(strs));

    }

    private static String solution(String[] strs) {
        String prefix= "";
        Character currentChar = null;
        for(int i =0; i<200;i++){
            currentChar = (strs[0].length()>i)?strs[0].charAt(i):null;
            for (String str : strs) {
                try {
                    if (currentChar != null) {
                        if (!currentChar.equals(str.charAt(i)))
                            return prefix;
                        else
                            currentChar = str.charAt(i);
                    } else {
                        return prefix;
                    }
                } catch (Exception e) {
                    return prefix;
                }
            }
            prefix = prefix.concat(currentChar.toString());
        }
        return null;
    }
}
