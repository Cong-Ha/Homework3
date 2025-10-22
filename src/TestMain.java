import abstractTest1Pack.XYZ;
import java.util.Scanner;

//option number 3, will not compile and execute successfully
//XYZ class does not have accessible methods inherited from ABC class

public class TestMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter greeting: ");
        String greetInput = scanner.next();
        XYZ xyz = new XYZ();
        xyz.FOO();
        System.out.println(xyz.DAY(greetInput));
        scanner.close();
    }
}