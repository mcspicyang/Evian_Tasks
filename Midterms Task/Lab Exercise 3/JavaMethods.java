/* Student Name: Evian Aya G. Semana
   Course: BSIT
   Activity: Java Methods
   Exercise: Exercise 3
   Description: It collects student information, calculates the average of grades, and 
   determines the equivalent letter or numeric grade based on user input. 
*/
import java.util.Scanner;

public class StudentGradeMan {

    // void method with 4 parameters
    static void studInfo(String studNum, String studName, String course, String yearLevel) {
        System.out.println("-------------------------------------");
        System.out.println("Student Number  : " + studNum);
        System.out.println("Student Name    : " + studName);
        System.out.println("Course          : " + course);
        System.out.println("Year Level      : " + yearLevel);
        System.out.println("-------------------------------------");
    }

    // value-returning method: switch on grade type, if-else for the ranges
    static String getEquiv(double average, char type) {
        String result;

        switch (Character.toUpperCase(type)) {
            case 'L':
                if (average >= 90) result = "A";
                else if (average >= 83) result = "B";
                else if (average >= 75) result = "C";
                else if (average >= 60) result = "D";
                else result = "F";
                break;

            case 'N':
                if (average >= 96) result = "4.00";
                else if (average >= 90) result = "3.50";
                else if (average >= 84) result = "3.00";
                else if (average >= 77) result = "2.50";
                else if (average >= 70) result = "2.00";
                else result = "1.00";
                break;

            default:
                result = "Invalid choice";
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Student Number : ");
        String studNum = sc.nextLine();
        System.out.print("Student Name   : ");
        String studName = sc.nextLine();
        System.out.print("Course         : ");
        String course = sc.nextLine();
        System.out.print("Year Level     : ");
        String yearLevel = sc.nextLine();

        // call the void method
        studInfo(studNum, studName, course, yearLevel);

        System.out.println("Enter Grades:");
        System.out.print("Grade 1 : ");
        double g1 = sc.nextDouble();
        System.out.print("Grade 2 : ");
        double g2 = sc.nextDouble();
        System.out.print("Grade 3 : ");
        double g3 = sc.nextDouble();

        double average = (g1 + g2 + g3) / 3;

        System.out.println("-------------------------------------");
        System.out.print("Display Letter Grade or Numeric Grade[L|N]? ");
        char type = sc.next().charAt(0);

        // call the value-returning method
        String equiv = getEquiv(average, type);
        String remarks = (average >= 75) ? "Passed" : "Failed";

        System.out.println("-------------------------------------");
        System.out.println("Student Details: " + studNum + " " + course + " " + yearLevel);
        System.out.println("Full Name: " + studName);
        System.out.printf("Average is      : %.2f%n", average);
        System.out.println((Character.toUpperCase(type) == 'L' ? "Letter Grade is" : "Numeric Grade is")
                + "  : " + equiv);
        System.out.println("Remarks         : " + remarks);
    }
}
