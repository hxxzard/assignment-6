import java.util.Scanner;

public class task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        String result = new StringBuilder(str).reverse().toString();

        System.out.println(result);
    }
}