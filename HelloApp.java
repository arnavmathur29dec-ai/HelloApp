public class HelloApp {
    public static void main(String[] args) {

        String message;

        if (args.length == 0) {
            message = "Hello, World!";
        } else {
            message = "Hello, " + String.join(", ", args) + "!";
        }

        System.out.println(message);
    }
}