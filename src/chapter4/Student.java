package chapter4;

public class Student {
    private String name;
    private int age;


    public Student(){

    }
    public Student(String name, int age){
        this.name = name;
        this.age = age;
    }

    //Get
//    public String getName(){
//        return this.name;
//    }
//
//    public int getAge(){
//        return this.age;
//    }

    //Set
//    public void setName(String name1){
//        this. name = name1;
//    }


    //getter & setter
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

    public void learnJava() {
        System.out.println("Learn Java");
    }
}