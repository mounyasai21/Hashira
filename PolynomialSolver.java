import java.io.*;
import java.math.BigInteger;
import java.util.*;
import java.util.regex.*;

public class PolynomialSolver {

    // Convert string in given base → BigInteger
    private static BigInteger parseInBase(String value, int base) {
        return new BigInteger(value, base);
    }

    public static void main(String[] args) throws Exception {
        // Read entire JSON file into string
        BufferedReader br = new BufferedReader(new FileReader("input2.json"));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) {
            sb.append(line.trim());
        }
        br.close();
        String json = sb.toString();

        // Extract n and k from the "keys" section
        Pattern nkPattern = Pattern.compile("\"n\"\\s*:\\s*(\\d+)\\s*,\\s*\"k\"\\s*:\\s*(\\d+)");
        Matcher nkMatcher = nkPattern.matcher(json);
        int n = 0, k = 0;
        if (nkMatcher.find()) {
            n = Integer.parseInt(nkMatcher.group(1));
            k = Integer.parseInt(nkMatcher.group(2));
        }

        // Map to hold coefficient index -> value
        TreeMap<Integer, BigInteger> map = new TreeMap<>();

        // Regex to capture entries like "2": {"base": "2", "value": "111"}
        Pattern entryPattern = Pattern.compile(
            "\"(\\d+)\"\\s*:\\s*\\{\\s*\"base\"\\s*:\\s*\"(\\d+)\"\\s*,\\s*\"value\"\\s*:\\s*\"([^\"]+)\""
        );
        Matcher matcher = entryPattern.matcher(json);

        while (matcher.find()) {
            int key = Integer.parseInt(matcher.group(1));   // coefficient index
            int base = Integer.parseInt(matcher.group(2));  // base
            String valueStr = matcher.group(3);             // number string
            BigInteger y = parseInBase(valueStr, base);     // convert
            map.put(key, y);
        }

        // Show polynomial
        if (map.isEmpty()) {
            System.out.println("No coefficients found in input.json");
            return;
        }

        int degree = map.lastKey();
        System.out.println("Polynomial degree = " + degree);
        for (int i = degree; i >= 0; i--) {
            BigInteger coeff = map.getOrDefault(i, BigInteger.ZERO);
            System.out.println("Coefficient of x^" + i + " = " + coeff);
        }
        System.out.println("Constant term c = " + map.getOrDefault(0, BigInteger.ZERO));

        // Print n and k also
        System.out.println("n = " + n + ", k = " + k);
    }
}
