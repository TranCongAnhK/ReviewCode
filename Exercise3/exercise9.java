
package Exercise3;
    import java.util.Scanner;
public class exercise9 {
    public static void main(String[] args) {
        Scanner a = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int b = a.nextInt();
        a.nextLine();
        System.out.println("Enter an sentence: ");
        String c = a.nextLine();
        System.out.println("Number: "+b);
        System.out.println("Sentence: "+c);
    }
}
