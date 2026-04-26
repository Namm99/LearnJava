package testLambda.MoreEx.Ex1;

@FunctionalInterface
public interface Person {
    void write(String firstName, String lastName);
}

@FunctionalInterface
interface Person1 {
    String write(String firstName, String lastName);
}
