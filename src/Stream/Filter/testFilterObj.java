package Stream.Filter;

import java.util.Arrays;
import java.util.List;

class Person{
    public int id;
    public String name;
    public int age;

    public Person(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + age;
    }
}

public class testFilterObj {
    public static void main(String[] args) {
        List<Person> listPerson = Arrays.asList(
                new Person(1, "Nam", 22),
                new Person(2, "Hà", 31),
                new Person(3, "Hải", 32)
        );
        //Lọc người trên 30 tuổi.
        listPerson.stream().filter(person -> person.age > 30).forEach(System.out::println);
    }
}
