import java.util.Scanner;

public class ch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char cha = sc.next().charAt(0);

        if (cha == 'a' || cha == 'e' || cha == 'i' || cha == 'o' || cha == 'u' ||
            cha == 'A' || cha == 'E' || cha == 'I' || cha == 'O' || cha  == 'U') {
            System.out.println("Vowel");
        } else {
            System.out.println("Consonant");
        }
    }
}