public class HelloApp {
    public static void main(String[] args) {

        String message;

        if (args.length == 0) {
            message = "Hello, World!";
        } else {

            StringBuilder names = new StringBuilder();

            for (String name : args) {
                names.append(name).append(", ");
            }

            // Remove last comma and space
            String result = names.substring(0, names.length() - 2);

            message = "Hello, " + result + "!";
        }

        System.out.println(message);
    }
}