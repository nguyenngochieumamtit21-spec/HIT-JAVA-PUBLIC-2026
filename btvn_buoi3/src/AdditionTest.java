import java.util.Scanner;
import java.util.Random;

public class AdditionTest {
    public static void main(String[] args) {
        Random rand = new Random();
        Scanner sc = new Scanner(System.in);

        int a = rand.nextInt(101);
        int b = rand.nextInt(101);

        int c = rand.nextInt(201);

        System.out.println(a + " + " + b + " = " + c);

        if(sc.hasNextLine()){
            String answer = sc.nextLine().trim();

            boolean isCorrectMath = (a + b == c);

            if (isCorrectMath && answer.equalsIgnoreCase("phép tính đúng")) {
                System.out.println("Bạn đã trả lời đúng");
            } else if (!isCorrectMath && answer.equalsIgnoreCase("phép tính sai")) {
                System.out.println("Bạn đã trả lời đúng");
            } else {
                System.out.println("Bạn đã trả lời sai");
            }
        }
        sc.close();
    }
}
