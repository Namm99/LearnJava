package Stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class Person{
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person[" +
                "name='" + name + '\'' +
                ", age=" + age +
                ']';
    }
}


public class Sorted {
    public static void main(String[] args) {

        //Sorted(gộp nhiều phần tử → thành 1 giá trị duy nhất)
        List<Integer> numbers = Arrays.asList(5, 2, 9, 1, 7, 3);
        List<Integer> sortedNumbers = numbers.stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println(sortedNumbers); // Kết quả: [1, 2, 3, 5, 7, 9]




        List<Person> persons = Arrays.asList(
                new Person("John", 30),
                new Person("Alice", 25),
                new Person("Bob", 35),
                new Person("Charlie", 20)
        );

        List<Person> sortedPersons = persons.stream()
                .sorted(Comparator.comparing(Person::getAge)) // Sắp xếp theo tuổi
                .collect(Collectors.toList());
        System.out.println(sortedPersons);

        //toArray(): Chuyển stream thành một mảng.
        Integer [] arr = numbers.stream().toArray(Integer[]::new);
        System.out.println(Arrays.toString(arr));
    }
}
