import java.util.ArrayList;
import java.util.List;

public class PermutationsGenerator {
    private static List<String> generatePermutations(String str) {
        List<String> result = new ArrayList<>();
        permute(str,"",result);
        return result;
    }

    private static void permute(String str, String prefix, List<String> result) {
        if (str.isEmpty()){
            result.add(prefix);
        } else {
            for (int i = 0; i < str.length(); i++) {
                String rem = str.substring(0,i) + str.substring(i+1);
                permute(rem, prefix+str.charAt(i),result);

            }
        }
    }

    public static void main(String[] args) {
        String str = "abc";
        List<String> permutations = generatePermutations(str);
        System.out.println(permutations);
    }


}
