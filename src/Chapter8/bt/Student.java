package Chapter8.bt;

public class Student extends Person{
    private int mark;
    private String grade;

    public Student(String name, String id, int age, int mark) {
        super(name, id, age);
        this.mark = mark;//Không khởi tạo grade vì nó dựa vào mark để trả result
    }

    public int getMark() {
        return mark;
    }

    public void setMark(int mark) {
        this.mark = mark;
    }

    public String getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        return "Student{" +
                "mark=" + mark +
                ", grade='" + grade + '\'' +
                '}';
    }

    public void setGrade(){
        if(this.mark >= 8){
            this.grade = "A";
        } else if (this.mark >=7) {
            this.grade = "B";
        } else if (this.mark >=6) {
            this.grade = "C";
        } else if (this.mark >=5) {
            this.grade = "D";
        }else{
            this.grade = "Tach";
        }
//        if(this.mark >= 8) this.grade = "A";
//        if(this.mark >= 7 && this.mark < 8) this.grade = "B";
//        if(this.mark >= 6 && this.mark < 7) this.grade = "C";
//        if(this.mark >= 5 && this.mark < 6) this.grade = "D";
//        if(this.mark < 5) this.grade = "Tach";



    }
}
