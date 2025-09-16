

import java.util.Scanner;

public class Attendance {
    public static void main (String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Total Number Of Classes: ");
        int totalClasses = s.nextInt();

        System.out.println("Number of Attended Classes: ");
        int attendedClasses = s.nextInt();

        int absentClasses = totalClasses - attendedClasses;
        double percentage = (attendedClasses*100.0) / totalClasses;
        System.out.println("Total Absences: " + absentClasses);
        System.out.println("Attendance Percentage is: " + percentage + "%");

        }
    }
