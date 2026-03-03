
package Exercise3;
    import java.util.Scanner;
public class exercise10 {
    public static void main(String[] args) {
        Scanner a = new Scanner(System.in);
        a.useDelimiter("##|\n");
        System.out.println("Enter words separated by '##': ");
        while(a.hasNext()){
            System.out.println(a.next());
        }
        a.close();
    }
}
