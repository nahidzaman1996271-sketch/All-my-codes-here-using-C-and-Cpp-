public class Student {
    private String name;
    public static int numberOfStudents = 0;

    public Student(){
        name = "No Name";
        numberOfStudents++;
    }
    
    public Student(String name){
        this.name = name;
        numberOfStudents++;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name=name;
    }

}
