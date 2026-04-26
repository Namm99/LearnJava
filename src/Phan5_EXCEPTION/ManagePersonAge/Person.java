package Phan5_EXCEPTION.ManagePersonAge;

public class Person {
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

    public void setAge(int age) throws Exception{
        if(age < 0 || age> 120){
            throw new Exception("Tuổi không hợp lệ");
        } else{
            System.out.println("Tuổi hợp lệ");
            this.age = age;
        }
    }

}
