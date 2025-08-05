public class PalindromeChecker {

    public static boolean isPalindrome(String s){
        String cleanedStr = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        System.out.println(cleanedStr);
        int n = cleanedStr.length();
        for (int i=0; i < n/2; i++){
            if (cleanedStr.charAt(i) != cleanedStr.charAt(n-1-i)){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        System.out.println(isPalindrome("А роза упала на лапу Азора"));
        System.out.println(isPalindrome("Не паліндром"));
        System.out.println(isPalindrome("ww nww"));
        System.out.println(isPalindrome("Wxee"));
    }
}
