
package Exercise3;
    import java.util.Scanner;
public class exercise2 {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Nhap ten: ");
        String a = keyboard.nextLine();
        Scanner numbers = new Scanner(System.in);
        System.out.print("Nhap tuoi: ");
        int so = numbers.nextInt();
        System.out.println("Hello "+ a +" you are "+ so + " years old");
}
}