public class StudentTest {
    public static void main(String[] args) {
        Student s1 = new Student();
        System.out.println(s1.getName());

        Student s2 = new Student("Elizabeth");
        System.out.println(s2.getName());

        Student s3 = new Student("Teylor");
        System.out.println(s3.getName());

        System.out.println(Student.numberOfStudents);
    }
}