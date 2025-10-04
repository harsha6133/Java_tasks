public class Shadow {
    static int a = 10;

    static {
        System.out.println("Class-level (static block): " + a);
    }

    public static void main(String[] args) {
        int a = 20;  // Local variable shadows static variable

        System.out.println("Local a: " + a); // 20
        System.out.println("Class-level a: " + Shadow.a); // 10
    }
}
