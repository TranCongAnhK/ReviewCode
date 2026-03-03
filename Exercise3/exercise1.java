
package Exercise3;
      import java.util.Scanner;
public class exercise1 {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Nhap ten: ");
        String a = keyboard.nextLine();
        Scanner numbers = new Scanner(System.in);
        System.out.print("Nhap tuoi: ");
        int so = numbers.nextInt();
        System.out.println(a+so);
    }
}
