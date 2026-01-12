import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Student student = new Student();
        Student student1 = new Student();

        student.setName("Amir");
        student.setGPA(3.45);
        System.out.println(student.getName() + " " + student.getGPA());
        student.setName("ZHandos");
        System.out.println(student.getName() + " " + student.getGPA());








        /*
        int n;
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();

        for (int i = 0; i<n; i++){
            System.out.print("number " + i + " ");
        }
         */
    }
}