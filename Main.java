import java.util.Scanner;

public class Main {
    public static void main(String[] argu) {
        courses course = new courses();
        info studentInfo = new info();
        GPA calc = new GPA();
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n========== Student System Menu ==========");
            System.out.println("1. Set Student Info");
            System.out.println("2. Save Student Info to File");
            System.out.println("3. Calculate GPA");
            System.out.println("4. Show Course Prerequisites");
            System.out.println("5. Add Course Prerequisite");
            System.out.println("6. Show all Courses");
            System.out.println("7. Check if Course Exists");
            System.out.println("0. Exit");
            System.out.println("=========================================");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter First Name: ");
                    String firstName = input.nextLine();
                    System.out.print("Enter Second Name: ");
                    String secondName = input.nextLine();
                    System.out.print("Enter ID: ");
                    int id = input.nextInt();
                    System.out.print("Enter GPA: ");
                    double gpa = input.nextDouble();
                    input.nextLine();
                    studentInfo.Set_value(firstName, secondName, id, gpa);
                    System.out.println("Student info set successfully.");
                    break;

                case 2:
                    studentInfo.store_info();
                    break;

                case 3:
                    double result = calc.calculate();
                    System.out.printf("Your GPA is: %.2f%n", result);
                    break;

                case 4:
                    System.out.print("Enter course name to show prerequisites: ");
                    String courseName = input.nextLine();
                    course.Show(courseName);
                    break;

                case 5:
                    System.out.print("Enter course name: ");
                    String newCourse = input.nextLine();
                    System.out.print("Enter prerequisite course: ");
                    String prereq = input.nextLine();
                    course.addCourse(newCourse, prereq);
                    break;
                case 6:
                    course.course_registed();
                    break;
                case 7:
                    System.out.print("Enter course name to check: ");
                    String checkCourse = input.nextLine();
                    if (course.is_there(checkCourse)) {
                        System.out.println("Course \"" + checkCourse + "\" exists in the system.");
                    } else {
                        System.out.println("Course \"" + checkCourse + "\" does NOT exist in the system.");
                    }
                    break;

                case 0:
                    System.out.println("The System is created by Mohamed Ahmed,GoodBye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 0);

        input.close();
    }
}