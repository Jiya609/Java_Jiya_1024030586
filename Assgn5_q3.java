import java.util.Optional;
import java.util.Objects;

class Result<T extends Number> {
    private T marks;
    private double threshold;

    Result(T marks, double threshold) {
        this.marks = Objects.requireNonNull(
                marks, "Marks cannot be null");

        this.threshold = threshold;
    }

    double calculatePercentage() {
        return marks.doubleValue();
    }

    boolean isPassed() {
        return calculatePercentage() >= threshold;
    }

    Optional<T> getMarks() {
        return Optional.ofNullable(marks);
    }

    void displayResult() {
        getMarks().ifPresent(m -> {
            System.out.println("Marks: " + m);
            System.out.println("Percentage: "
                    + calculatePercentage() + "%");
            System.out.println("Status: "
                    + (isPassed() ? "Pass" : "Fail"));
        });
    }
}

public class StudentResultDemo {
    public static void main(String[] args) {

        Result<Integer> student1 = new Result<>(85, 40);
        Result<Double> student2 = new Result<>(35.5, 40);

        System.out.println("Student 1 Result:");
        student1.displayResult();

        System.out.println("\nStudent 2 Result:");
        student2.displayResult();
    }
}
