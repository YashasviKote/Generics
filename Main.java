public class Main {

    // Generic method
    public static <T> void printValue(T value) {
        System.out.println("Value: " + value);
    }

    public static void main(String[] args) {

        // String Box
        Box<String> stringBox = new Box<>();
        stringBox.set("Java Generics");
        System.out.println(stringBox.get());

        // Integer Box
        Box<Integer> intBox = new Box<>();
        intBox.set(100);
        System.out.println(intBox.get());

        // Generic Method Usage
        printValue("Hello");
        printValue(500);
        printValue(3.14);
    }
}