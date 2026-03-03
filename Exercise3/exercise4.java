
package Exercise3;
    import java.util.Scanner;
public class exercise4 {
    public static void main(String[] args) {
        Scanner a = new Scanner(System.in);
        System.out.print("Nhap so thu 1: ");
        double number1 = a.nextDouble();
        Scanner b = new Scanner(System.in);
        System.out.print("Nhap so thuc 2: ");
        double number2 = b.nextDouble();
        System.out.println("Trung binh: "+ ((number1+number2)/2));
    }
}
