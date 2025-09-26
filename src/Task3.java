import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Cumleni daxil edin: ");
            String input = scanner.nextLine();

            StringBuilder sb = new StringBuilder(input);

            for (int i = 0; i < sb.length(); i++) {
                char ch = sb.charAt(i);


                if ("aeiouAEIOU".indexOf(ch) != -1) {
                    sb.setCharAt(i, '*');
                }
            }

            System.out.println("Nəticə: " + sb.toString());
        }
    }


