
import java.util.Scanner;

public class div {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        for (int i = 0; i <= a; i++) 
        {
            if(i%2==0 && i%5==0)
            {
                System.out.println(i);
            }    
        }
    }
}
