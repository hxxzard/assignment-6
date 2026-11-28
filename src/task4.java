import java.util.Scanner;

public class task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine().trim();

        int count;

        if (str.isEmpty()) {
            count = 0;
        } else {
            count = str.split("\\s+").length;
        }

        System.out.println("Words = " + count);
    }
}