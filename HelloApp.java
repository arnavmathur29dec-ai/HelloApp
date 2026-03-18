public class HelloApp {
    public static void main(String[] args) {

        String name = "World"; // default value

        // Check if argument is provided
        if (args.length > 0) {
            name = args[0];
        }

        // Print greeting
        System.out.println("Hello, " + name + "!");
    }
}