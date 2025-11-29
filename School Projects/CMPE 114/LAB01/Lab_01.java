package LAB01;
import java.util.Scanner;
public class Lab_01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String courseList = "CMPE113 CMPE114 CMPE223 CMPE224";
        String a = courseList.substring(0, 15);
        System.out.println(a);
        System.out.println(courseList.concat(a));
        String c1 = courseList.substring(0, 7);
        String c2 = courseList.substring(8, 15);
        String c3 = courseList.substring(16, 23);
        String c4 = courseList.substring(24, 31);
        System.out.println(c4 + c3 + c2 + c1);

        System.out.println("Enter a new course");
        String new_crs = input.next();
        String newStr = courseList.concat(" " + new_crs);
        String test = " ";
        for (int i = 0; i < newStr.length(); i++) {
            if (newStr.substring(i, i + 1) == " ") {
                }
        }
        System.out.println(newStr.replace(' ', '*'));
        input.close();
    }}