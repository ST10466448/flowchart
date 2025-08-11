import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        short num;
        short total = 0;

        while (total < 100) {
            System.out.println("Enter a number:");
            num = scanner.nextShort();
            System.out.println(total +"+"+ num);
            total = (short) (total + num);
        }
        System.out.println("The total equals or more than 100");
    }
}