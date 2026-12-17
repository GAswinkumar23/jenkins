public class HelloWorld {
    public static void main(String[] args) {
        String message = "CI/CD Pipeline ran successfully!";
        System.out.println(message);
        System.out.println("2 + 3 = " + add(2, 3));
    }

    public static int add(int a, int b) {
        return a + b;
    }
}
