import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class Decode {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base64 encoded string: ");
        String base64 = sc.next();

        // trim the ==
        String base64WOPadding = trimPadding(base64);
        // System.out.println("base64 without padding is "+ base64WOPadding); // **DEBUG PRINT**

        // Map the letters to Integers
        // A–Z: Values 0–25
        // a–z: Values 26–51
        // 0–9: Values 52–61
        // + and /: Values 62 and 63.
        HashMap<Character, Integer> mapper = Mapper();

        String fullBin = stringToIntegerToBinary(base64WOPadding, mapper);
        // System.out.println("bin is " + fullBin); // **DEBUG PRINT**

        // split into 8
        List<String> bin8split = bin8Split(fullBin);
        // System.out.println("splitted is "+ bin8split);

        String finalASCII = combineBinToASCII(bin8split);
        System.out.println(finalASCII);

        sc.close();

    }

    public static String trimPadding(String base64) {
        String base64WOPadding = base64;
        int pos = 0;
        for (int i = 0; i < base64.length(); i++) {
            char c = base64.charAt(i);
            if (Character.compare(c, '=') == 0) {
                pos = i;
                break;
            }
        }
        if (pos != 0) {
            base64WOPadding = base64.substring(0, pos);
        }
        return base64WOPadding;
    }

    public static HashMap<Character, Integer> Mapper() {
        HashMap<Character, Integer> mapper = new HashMap<>();
        // A–Z: Values 0–25
        for (char c = 'A'; c <= 'Z'; c++) {
            mapper.put(c, (c - 'A'));
        }
        // a–z: Values 26–51
        for (char c = 'a'; c <= 'z'; c++) {
            mapper.put(c, (c - 'a' + 26));
        }
        // 0–9: Values 52–61
        for (char c = '0'; c <= '9'; c++) {
            mapper.put(c, (c - '0' + 52));
        }

        // System.out.println(mapper); // **DEBUG PRINT**
        return mapper;

    }

    public static String stringToIntegerToBinary(String base64WOPadding, HashMap<Character, Integer> mapper) {
        StringBuilder bin = new StringBuilder();
        ArrayList<Integer> decimals = new ArrayList<>();
        ArrayList<String> binArray = new ArrayList<>();
        ArrayList<String> paddedBin = new ArrayList<>();
        for (int i = 0; i < base64WOPadding.length(); i++) {
            char c = base64WOPadding.charAt(i);
            decimals.add(mapper.get(c));
        }
        // System.out.println(decimals);
        for (Integer i : decimals) {
            binArray.add(Integer.toBinaryString(i));
        }
        // System.out.println(binArray);
        // System.out.println(binArray.size());
        for (int i = 0; i < binArray.size(); i++) {
            String tmp = binArray.get(i);
            while (tmp.length() != 6) {
                tmp = "0" + tmp;
            }
            paddedBin.add(tmp);
        }
        // System.out.println("final padded bin is: " + paddedBin);
        for (String b : paddedBin) {
            bin.append(b);
        }

        return bin.toString().trim();
    }

    public static List<String> bin8Split(String fullbin) {
        // System.out.println(fullbin);
        StringBuilder delimit8 = new StringBuilder();
        int cnt = 1;
        for (int i = 0; i < fullbin.length(); i++) {
            Character c = fullbin.charAt(i);
            delimit8.append(c);
            if (cnt == 8) {
                delimit8.append("/");
                cnt = 0;
            }
            cnt++;
        }
        // System.out.println(delimit8);
        return Arrays.asList(delimit8.toString().split("/"));
    }

    public static String combineBinToASCII(List<String> bin8split) {
        String finalASCII = "";
        for (String s : bin8split) {
            finalASCII += (char) (Integer.parseInt(s, 2));
        }
        return finalASCII;
    }

}
