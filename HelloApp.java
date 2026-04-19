public class HelloApp {
    public static void main(String[] args) {

        String message;

        // Check if names are given
        if (args.length > 0) {
            StringBuilder names = new StringBuilder();

            for (int i = 0; i < args.length; i++) {
                names.append(args[i]);

                // Add comma between names
                if (i < args.length - 1) {
                    names.append(", ");
                }
            }

            message = "Hello, " + names + "!";
        } else {
            message = "Hello, World!";
        }

        System.out.println(message);
    }
}