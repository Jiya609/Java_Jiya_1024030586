import java.util.Optional;
import java.util.Objects;

class Utility {

    // Check whether two objects are equal
    public static <T> boolean isEqual(T a, T b) {
        return Objects.equals(a, b);
    }

    // Return value or default
    public static <T> T getDefault(
            Optional<T> value, T defaultValue) {
        return value.orElse(defaultValue);
    }

    // Return maximum of two comparable objects
    public static <T extends Comparable<T>> T max(T a, T b) {
        return a.compareTo(b) >= 0 ? a : b;
    }

    // Check whether an object is null
    public static boolean isNull(Object obj) {
        return Objects.isNull(obj);
    }
}

public class GenericUtilityDemo {
    public static void main(String[] args) {

        // isEqual()
        System.out.println("Strings Equal: "
                + Utility.isEqual("Java", "Java"));

        System.out.println("Integers Equal: "
                + Utility.isEqual(10, 20));

        // getDefault()
        Optional<String> name = Optional.of("Alice");
        Optional<String> emptyName = Optional.empty();

        System.out.println("Name: "
                + Utility.getDefault(name, "Unknown"));

        System.out.println("Default Name: "
                + Utility.getDefault(emptyName, "Unknown"));

        // max()
        System.out.println("Maximum Integer: "
                + Utility.max(25, 50));

        System.out.println("Maximum String: "
                + Utility.max("Apple", "Mango"));

        // isNull()
        String str = null;
        String text = "Hello";

        System.out.println("Is str null? "
                + Utility.isNull(str));

        System.out.println("Is text null? "
                + Utility.isNull(text));
    }
}
