public class HelloApp {
    public static void main(String[] args) {

        String message;

        // If no arguments given
        if (args.length == 0) {
            message = "Hello, World!";
        } else {

            StringBuilder names = new StringBuilder();
            boolean first = true;

            // Enhanced for loop
            for (String name : args) {
                if (!first) {
                    names.append(", ");
                }
                names.append(name);
                first = false;
            }

            message = "Hello, " + names + "!";
        }

        System.out.println(message);
    }
}