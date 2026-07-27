import java.util.Scanner;

public class CheckSymmetry {
    public static boolean isPalindrome(String s){
        int left = 0;
        int right = s.length() - 1;

        while(left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        if(sc.hasNextLine()){
            String input = sc.nextLine();

            if(isPalindrome(input)){
                System.out.println(input.toUpperCase() + " chuỗi này đối xứng");
            } else {
                System.out.println(input + " chuỗi này không đối xứng");
            }
        }
        sc.close();
    }
}
