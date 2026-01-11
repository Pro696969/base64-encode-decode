import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your string: ");
        String str = sc.next();

        // Convert to ASCII/Binary
        String binary = strToBinary(str);
        // System.out.println(binary); // **DEBUG PRINT**

        // Group the bits in 6, and add padding 0s in the end if required
        String groupedSix = groupIntoSix(binary);
        // System.out.println("grouped into 6 are: " + groupedSix); // **DEBUG PRINT**

        // Map to alphabet
        // A–Z: Values 0–25
        // a–z: Values 26–51
        // 0–9: Values 52–61
        // + and /: Values 62 and 63.
        HashMap<Integer, Character> mapper = Mapper();

        // 1. Convert to decimal values
        // 2. Map those decimal Values to alphabets
        String base64encodeWOPadding = binaryToIntegerToMapping(groupedSix, mapper);
        
        // make the final OP a multiple of 4 by adding = as padding
        String finalBase64encode = base64encodeWOPadding;
        if (base64encodeWOPadding.length() % 4 != 0) {
            finalBase64encode = finalPadding(base64encodeWOPadding);
        }
        System.out.println(finalBase64encode);

        sc.close();
    }

    public static String strToBinary(String str) {
        byte[] bytes = str.getBytes();
        StringBuilder binary = new StringBuilder();

        for (byte b : bytes) {
            String binRepr = Integer.toBinaryString(b & 0xFF);

            // to ensure 8bit repr, pad with 0s in the front
            while (binRepr.length() < 8) {
                binRepr = "0" + binRepr;

            }
            binary.append(binRepr).append(" ");
        }
        return binary.toString().trim();
    }

    public static String groupIntoSix(String bin) {
        StringBuilder groupedSix = new StringBuilder();
        int cnt = 0;
        for (int i = 0; i < bin.length(); i++) {
            char c = bin.charAt(i);
            if (Character.compare(c, ' ') == 0) {
                continue;
            } else if (cnt == 6) {
                groupedSix.append(" ");
                cnt = 0;
            }
            cnt++;
            groupedSix.append(c);
        }
        // System.out.println("first attempt to group 6 is: " + groupedSix); // **DEBUG PRINT**
        // append padding 0s to make it length 6
        int pos = 0;
        for (int i = groupedSix.length() - 1; i >= 0; i--) {
            if (groupedSix.charAt(i) == ' ') {
                pos = i;
                break;
            }
        }
        String lastSix = groupedSix.substring(pos + 1);
        int lastSixLen = lastSix.length();
        // System.out.println("last to be six are: " + lastSix); // **DEBUG PRINT**
        while (lastSixLen != 6) {
            lastSixLen += 1;
            groupedSix.append("0");
        }
        return groupedSix.toString().trim();
    }

    public static HashMap<Integer, Character> Mapper() {
        HashMap<Integer, Character> mapper = new HashMap<>();
        // A–Z: Values 0–25
        for (char c = 'A'; c <= 'Z'; c++) {
            mapper.put((c - 'A'), c);
        }
        // a–z: Values 26–51
        for (char c = 'a'; c <= 'z'; c++) {
            mapper.put((c - 'a' + 26), c);
        }
        // 0–9: Values 52–61
        for (char c = '0'; c <= '9'; c++) {
            mapper.put((c - '0' + 52), c);
        }

        // System.out.println(mapper); // **DEBUG PRINT**
        return mapper;
    }

    public static String binaryToIntegerToMapping(String groupedSix, HashMap<Integer, Character> mapper) {
        // 000000 000000 00000
        // System.out.println("gouped six is:" + groupedSix); // **DEBUG PRINT**
        ArrayList<Integer> decimals = new ArrayList<>();
        for (int i = 0; i < groupedSix.length(); i += 7) {
            decimals.add(Integer.parseInt(groupedSix.substring(i, i + 6), 2));
        }
        // System.out.println("ints is " + decimals); // **DEBUG PRINT**
        StringBuilder base64encode = new StringBuilder();
        for (Integer deci : decimals) {
            base64encode.append(mapper.get(deci));
        }
        return base64encode.toString().trim();
    }

    public static String finalPadding(String base64encode) {
        while (base64encode.length() % 4 != 0) {
            base64encode += "=";
        }
        return base64encode;
    }
}