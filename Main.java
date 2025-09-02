public class Main {
    public static void main(String[] args) {
        Student student1 = new Student("Mehmet", "Akay", 101);
        Student student2 = new Student("Ayşe", "Yılmaz", 102);
        Student student3 = new Student("Ali", "Demir", 103);

        System.out.println(student1);
        System.out.println(student2);
        System.out.println(student3);

        Student student4 = new Student("Mehmet", "Akay", 101);

        System.out.println("student1 equals student4: " + student1.equals(student4));
        System.out.println("student1 hashCode == student4 hashCode: " + (student1.hashCode() == student4.hashCode()));
    }
}
