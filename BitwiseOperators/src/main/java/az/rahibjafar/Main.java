package az.rahibjafar;

public class Main {
    public static void main(String[] args) {
        int ip = IpUtil.pack(192, 168, 1, 10);
        System.out.println("Packed int: " + ip);
        System.out.println("IP string:  " + IpUtil.toString(ip));
        int hashCode = 123;
        int length = 16;
        int index = hashCode & (length - 1);

        System.out.println(index); // 11
    }
}