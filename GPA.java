import java.util.HashMap;
import java.util.Scanner;

// using weighted mean to calculate GPA
public class GPA {
    private String degree;
    private int credit;
    public GPA() {
        assign_Grades();
    }
    private Scanner input = new Scanner(System.in);
    private HashMap<String,Double> Grade = new HashMap<>();
    private void assign_Grades() {
        Grade.put("A+",4.0);
        Grade.put("A",3.7);
        Grade.put("A-",3.4);
        Grade.put("B+",3.2);
        Grade.put("B",3.0);
        Grade.put("B-",2.8);
        Grade.put("C+",2.6);
        Grade.put("C",2.4);
        Grade.put("C-",2.2);
        Grade.put("D+",2.0);
        Grade.put("D",1.5);
        Grade.put("D-",1.0);
        Grade.put("F",0.0);
    }

    public double calculate() {
        double sum_Grades = 0;
        int sum_Credits = 0;
        int n; // No. Subjects
        System.out.print("Entre Number of Subjects you want to Calculate:");
        n = input.nextInt();
        for(int i = 0;i<n;i++) {
            System.out.print("Enter Hour of Subject" + (i + 1) + ':');
            credit = input.nextInt();
            sum_Credits +=credit;
            input.nextLine(); // Clean Buffer
            System.out.print("Enter Grade of Subject" + (i + 1) + ':');
            degree = input.nextLine();
            if(Grade.containsKey(degree)) {
                sum_Grades += (Grade.get(degree)) * credit;
            }
            else {
                System.out.println("if you are enter Grade Not found,adding Grade F (by default)");
                sum_Grades += Grade.get("F") * credit;
            }
        }
        return sum_Grades / sum_Credits ;
    }
}