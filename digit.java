import java.util.*;
class digit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println(a);
        int first = a%10;
        int middle = a/10;
        int last = middle/10;
        System.out.println("First: "+last);
        System.out.println("Last: "+first);
    }
}
