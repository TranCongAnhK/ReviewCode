package Exercise3;
import java.util.Scanner;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.text.ParseException;

public class exercise11 {
    static class Student {
        String id;
        String fullName;
        Date birthday;
        String major;
        float gpa;

        void EnterAndDisplaySudentIfor() throws ParseException {
            Scanner a = new Scanner(System.in);

            System.out.print("Enter ID: ");
            id = a.nextLine(); 

            System.out.print("Enter fullname: ");
            fullName = a.nextLine();

            System.out.print("Enter Birthday (dd/MM/yyyy): ");
            String C = a.nextLine();
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            birthday = sdf.parse(C);

            System.out.print("Enter major: ");
            major = a.nextLine();

            System.out.print("Enter gpa: ");
            gpa = Float.parseFloat(a.nextLine());

            DisplayStudenID();
        }

        void DisplayStudenID() {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            System.out.println("ID: " + id);
            System.out.println("Fullname: " + fullName);
            System.out.println("Birthday: " + sdf.format(birthday)); 
            System.out.println("Major: " + major);
            System.out.println("Gpa: " + gpa);
        }
    }

    public static void main(String[] args) throws Exception {
        Student ab = new Student();
        ab.EnterAndDisplaySudentIfor();
    }
}
