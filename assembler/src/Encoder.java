public class Encoder {
    public static String toBin(int in, int len) {
        return String.format("%" + len + "s", Integer.toBinaryString(in)).replace(" ", "0");
    }

    public static String toHex(String in, int len) {
        return String.format("%" + len + "s", Integer.toHexString(Integer.parseInt(in, 2))).replace(" ", "0");
    }

    public static String toHex(int in, int len) {
        return String.format("%" + len + "s", Integer.toHexString(in)).replace(" ", "0");
    }
}
