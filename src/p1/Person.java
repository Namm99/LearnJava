package p1;

class Person {
    static int dem = 0;
    public String name;

    public Person(String name) {
        this.name = name;
        dem += 1;
    }

    public static void main(String[] args) {
        Person p1 = new Person("nam1");
        Person p2 = new Person("nam2");
        Person p3 = new Person("nam3");

        System.out.println(dem);
    }
}








