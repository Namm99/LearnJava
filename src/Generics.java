class Student <I,A, N extends Number>{ // N được giới hạn chỉ kiểm number
    private I id;
    private A age;
    private N birth;

    public Student( I id,A age, N birth) {
        this.id = id;
        this.age = age;
        this.birth = birth;
    }

    public I getId() {
        return id;
    }

    public A getAge() {
        return age;
    }

    public N getBirth(){
        return birth;
    }
}

//===============================================
//Main
public class Generics {
    public static void main(String[] args) {
        Student<Integer, String, Integer> s1 = new Student<>(1, "12", 2004);
        System.out.println("Info: "+ s1.getId()+ " "+ s1.getAge()+ " "+s1.getBirth());
        Student<Integer, Integer, Long> s2 = new Student<>(1, 12, 2004L);
        System.out.println("Info: "+ s2.getId()+ " "+ s2.getAge()+ " "+s2.getBirth());
        Student<String, String, Float> s3 = new Student<>("1", "12", 2004f);
        System.out.println("Info: "+ s3.getId()+ " "+ s3.getAge()+ " "+s3.getBirth());


        printer("123");
        printer(123);
    }

    //Phương thức Generics
    public static<V> void printer(V value){
        System.out.println(value);
    }
}
