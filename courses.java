import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
public class courses {
    private HashMap<String,ArrayList<String>> pre_courses = new HashMap<>();
    public courses() {
        pre_courses.put("Math3",new ArrayList<>());
        pre_courses.get("Math3").add("Math1");
        pre_courses.get("Math3").add("Math2");
        pre_courses.put("Logic",new ArrayList<>());
        pre_courses.get("Logic").add("Electroincs");
        pre_courses.put("OOP",new ArrayList<>());
        pre_courses.get("OOP").add("Structure Programming");
        pre_courses.get("OOP").add("Intro to Cs");
        pre_courses.put("Web",new ArrayList<>());
        pre_courses.get("Web").add("OOP");
        pre_courses.put("Structure Programming",new ArrayList<>());
        pre_courses.get("Structure Programming").add("Intro to Cs");

    }
    public boolean is_there(String Key) {
        return pre_courses.containsKey(Key);
    }
    public void addCourse(String key, String value) {
        pre_courses.computeIfAbsent(key, k -> new ArrayList<>()).add(value);
        System.out. println("Done: " + key + " -> " + value);
    }
    public void Show(String Key) {
    if (!pre_courses.containsKey(Key)) {
        System.out.println("Course not found");
        return;
    }

    for (String course : pre_courses.get(Key)) {
        System.out.println(course);
        }
    }
    public void course_registed() {
        for (Map.Entry<String, ArrayList<String>> entry : pre_courses.entrySet()) {
            System.out.println("Course: " + entry.getKey());
            System.out.println("Prerequisites: " + entry.getValue());
            System.out.println("-------------------");
        }
    }

}