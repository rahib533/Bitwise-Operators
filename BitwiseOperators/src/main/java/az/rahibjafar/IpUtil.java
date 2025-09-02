package az.rahibjafar;

public class IpUtil {
    public static int pack(int a, int b, int c, int d) {
        return  ((a & 0xFF) << 24) |
                ((b & 0xFF) << 16) |
                ((c & 0xFF) <<  8) |
                ((d & 0xFF));
    }

    public static int[] unpack(int ip) {
        int a = (ip >>> 24) & 0xFF; // >>> unsigned right shift
        int b = (ip >>> 16) & 0xFF;
        int c = (ip >>>  8) & 0xFF;
        int d = (ip)        & 0xFF;
        return new int[]{a, b, c, d};
    }

    public static String toString(int ip) {
        int[] o = unpack(ip);
        return o[0] + "." + o[1] + "." + o[2] + "." + o[3];
    }
}
