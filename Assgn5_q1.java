public class GenericSum {

    public static <T extends Number> double calculateSum(T[] arr) {
        double sum = 0;

        for (T num : arr) {
            sum += num.doubleValue();
        }

        return sum;
    }

    public static void main(String[] args) {
        Integer[] intArr = {10, 20, 30, 40};
        Float[] floatArr = {1.5f, 2.5f, 3.5f};
        Double[] doubleArr = {10.5, 20.5, 30.5};

        System.out.println("Sum of Integers: " +
                calculateSum(intArr));

        System.out.println("Sum of Floats: " +
                calculateSum(floatArr));

        System.out.println("Sum of Doubles: " +
                calculateSum(doubleArr));
    }
}
