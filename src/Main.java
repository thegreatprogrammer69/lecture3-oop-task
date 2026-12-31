import inheritance.Dog;
import composition.Car;
import aggregation.Student;
import aggregation.Group;

public class Main {
    public static void main(String[] args) {
        System.out.println("Inheritance:");
        Dog dog = new Dog();
        dog.eat();
        dog.makeSound();

        System.out.println("\nComposition:");
        Car car = new Car();
        car.start();

        System.out.println("\nAggregation:");
        Student student = new Student("Alex");

        Group group = new Group();
        group.addStudent(student);
        group.showStudents();

        // The same student can be added to another group.
        Group secondGroup = new Group();
        secondGroup.addStudent(student);
        secondGroup.showStudents();
    }
}
