package chapter7.bt;

public class StudentMachine extends Student{
    private double scoreCNC;
    private double scorePNC;

    public StudentMachine(double scoreCNC, double scorePNC) {
        super();
        this.scoreCNC = scoreCNC;
        this.scorePNC = scorePNC;
    }

    public double getScoreCNC() {
        return scoreCNC;
    }

    public void setScoreCNC(double scoreCNC) {
        this.scoreCNC = scoreCNC;
    }

    public double getScorePNC() {
        return scorePNC;
    }

    public void setScorePNC(double scorePNC) {
        this.scorePNC = scorePNC;
    }

    @Override
    double getScore() {
        return (this.scoreCNC + this.scorePNC)/2;
    }
}
