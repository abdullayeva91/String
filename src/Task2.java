import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        System.out.println("Ifadeni daxil edin: ");
        String originalString = scanner.nextLine();
        String cleaned =originalString.replaceAll("[^a-zA-Z0-9]","");
        String normalized = cleaned.toLowerCase();
        String reserved = new StringBuilder(normalized).reverse().toString();
        if (normalized.equals(reserved)) {
            System.out.println("Bu ifade polidromdur ");

        }else {
            System.out.println("Bu ifade polidrom deyil ");
        }
    }
}
