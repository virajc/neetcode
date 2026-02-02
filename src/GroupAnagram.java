import java.lang.reflect.Array;
import java.util.*;

public class GroupAnagram {
    static void main() {
        String []strs ={"act","pots","tops","cat","stop","hat"};
        System.out.println(solution(strs));
    }
    public static List<List<String>> solution(String[] strs) {
        HashMap<Long, ArrayList<String>> map = new HashMap<>();
        for(String s : strs){
            Long hash = 1L;
            for(Character c : s.toLowerCase().toCharArray()){
                hash *= c;
            }
            ArrayList<String> a = (map.get(hash));
            if(a == null) {
               a = new ArrayList<String>();

            }
            a.add(s);
            map.put(hash,a);
        }
        List<List<String>> res= new ArrayList<>(map.values());
        return res;
    }

}
