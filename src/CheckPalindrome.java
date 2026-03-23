public class CheckPalindrome {
    public static boolean isPallindrome(String str){
        String reversed = "";
        for (int i = str.length()-1; i >=0 ; i--) {
            reversed += str.charAt(i);

        }
        return str.equals(reversed);
    }



    public static void main(String[] args) {
        System.out.println(isPallindrome("cat"));
    }
}
