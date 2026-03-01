import java.io.FileWriter;
import java.io.IOException;

public class info {
    private String first_name;
    private String second_name;
    private int ID;
    private double GPA;

    public info() {
        first_name = "N/A";
        second_name = "N/A";
        ID = 0;
        GPA = 0;
    }

    public void Set_value(String s1, String s2, int id, double gpa) {
        first_name = s1;
        second_name = s2;
        ID = id;
        GPA = gpa;
    }

    public void store_info() {
        String FilePath = first_name + '_' +second_name+ ".txt";
        try (FileWriter writer = new FileWriter(FilePath)) {
            writer.write("First Name : " + first_name + "\n");
            writer.write("Second Name : " + second_name + "\n");
            writer.write("Student ID : " + ID + "\n");
            writer.write("Student GPA : " + GPA + "\n");
            System.out.println("The File is created");
        } catch (IOException e) {
            System.out.println("Couldn't create file");
        }
    }
}