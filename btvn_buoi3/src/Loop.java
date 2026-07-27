import java.util.Scanner;

public class Loop {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        if(sc.hasNextInt()) {
            int n = sc.nextInt();
            int[] arr = new int[n];

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            int count = 0;

            int prev = -1;
            int current = -1;
            int index = 0;

            for (int x : arr) {
                if (index >= 2) {

                    if (current > prev && current > x) {
                        count++;
                    }
                }

                prev = current;
                current = x;
                index++;
            }
            System.out.println(count);
        }
        sc.close();
    }
}
