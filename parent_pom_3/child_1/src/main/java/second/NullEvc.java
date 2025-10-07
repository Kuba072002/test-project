package second;

public class NullEvc {

    public static void main(String[] args) {
        String message = getMessage();

        System.out.println("Message length: " + message.length());
    }

    private static String getMessage() {
        if (System.currentTimeMillis() % 2 == 0) {
            return "Hello, world!";
        }
        return null;
    }
}
