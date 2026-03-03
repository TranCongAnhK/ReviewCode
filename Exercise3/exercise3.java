
package Exercise3;
    import java.util.Scanner;
public class exercise3 {
    public static void main(String[] args) {
        Scanner numbers = new Scanner(System.in);
        System.out.print("Nhap a: ");
        int a = numbers.nextInt();
        Scanner numberss = new Scanner(System.in);
        System.out.print("Nhap b: ");
        int b = numberss.nextInt();
        System.out.println("Tong hai so nguyen: "+ (a+b));
    }
}
