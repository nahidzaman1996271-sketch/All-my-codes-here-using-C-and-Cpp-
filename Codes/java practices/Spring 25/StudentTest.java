class Student{
    
    private String name;
    public static int numberOfStudents = 0;

    Student(){
        name = "No Name";
        numberOfStudents++;
    }

    Student(String name){
        this.name = name;
        numberOfStudents++;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }
}

public class StudentTest {
    public static void main(String[] args) {
        Student s1 = new Student();
        System.out.println(s1.getName());

        Student s2 = new Student("Elizabeth");
        System.out.println(s2.getName());

        Student s3 = new Student("Taylor");
        System.out.println(s3.getName());

        System.out.println(Student.numberOfStudents);
    }
}