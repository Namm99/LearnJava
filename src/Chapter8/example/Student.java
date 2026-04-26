package Chapter8.example;

public class Student extends Person{
    private double score;
    private String grade;

    public Student(String id, String name, int age, double score) {
        super(id, name, age);
        this.score = score;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade() {
        if(this.score >= 8 && this.score <= 10){
            this.grade = "A";
        } else if (this.score >= 7 && this.score < 8) {
            this.grade = "B";
        }else if (this.score >= 6 && this.score < 7) {
            this.grade = "C";
        }else if (this.score >= 5 && this.score < 6) {
            this.grade = "D";
        }else{
            this.grade = "Tach";
        }
    }

    @Override
    public String toString() {
        return "Student{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", score=" + score +
                ", grade='" + grade + '\'' +
                '}';    }
}
