public class Main {
    public static void main(String[] args) {
        Person person1 = new Person("John", "Doe", false);
        Person person2 = new Person("Jane", "Smith", true);
        Teacher teacher1 = new Teacher("Alice", "Johnson", true, "Mathematics", new String[]{"Algebra", "Calculus"});
        Teacher teacher2 = new Teacher("Bob", "Brown", false, "Physics", new String[]{"Mechanics", "Optics"});
        Student student1 = new Student("Charlie", "Davis", false, 12345);
        Student student2 = new Student("Diana", "Miller", true, 67890);
        PhdStudent phdStudent1 = new PhdStudent("Eve", "Wilson", true, 54321, "Computer Science", new String[]{"Artificial Intelligence", "Machine Learning"});
        PhdStudent phdStudent2 = new PhdStudent("Frank", "Taylor", false, 98765, "Biology", new String[]{"Genetics", "Microbiology"});

        System.out.println(person1);
        System.out.println(person2);
        System.out.println(teacher1);
        System.out.println(teacher2);
        System.out.println(student1);
        System.out.println(student2);
        System.out.println(phdStudent1);
        System.out.println(phdStudent2);

        int a = 5;
        int b = 10;
        int[] numbers = {1, 2, 3, 4, 5};

        System.out.println("Min: " + MathDemo.min(a, b));
        System.out.println("Max: " + MathDemo.max(a, b));
        System.out.println("Sum: " + MathDemo.sum(numbers));
    }
}
