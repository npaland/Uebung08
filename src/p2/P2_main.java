package p2;

public class P2_main {
    public static void main(String[] args) {
        String ergebnis = shortenToLowerCase("RindfLeischetikETTierung", 13);
        System.out.println(ergebnis);
    }
    public static String shortenToLowerCase (String input, int shortenBy) {
        if (shortenBy >= input.length()) {
            return "";
        }

        int endIndex = input.length() - shortenBy;
        return input.substring(0, endIndex).toLowerCase();
    }
}
