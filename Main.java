import java.io.*;
import java.math.BigInteger;
import java.util.*;
import java.util.regex.*;

public class Main {
    static class Point {
        BigInteger x, y;
        Point(BigInteger x, BigInteger y) {
            this.x = x;
            this.y = y;
        }
    }
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null && !line.isEmpty()) {
            sb.append(line);
        }
        String json = sb.toString();
        int n = extractSingleInt(json, "\"n\"");
        int k = extractSingleInt(json, "\"k\"");
        List<Point> points = new ArrayList<>();
        Pattern p = Pattern.compile("\"(\\d+)\"\\s*:\\s*\\{([^}]*)\\}");
        Matcher m = p.matcher(json);
        while (m.find()) {
            String xStr = m.group(1);
            String block = m.group(2);
            int base = extractSingleInt(block, "\"base\"");
            String value = extractString(block, "\"value\"");
            BigInteger x = new BigInteger(xStr);
            BigInteger y = new BigInteger(value, base);
            points.add(new Point(x, y));
        }
        BigInteger result = lagrangeAtZero(points.subList(0, k));
        System.out.println(result);
    }
    static BigInteger lagrangeAtZero(List<Point> pts) {
        BigInteger res = BigInteger.ZERO;

        for (int i = 0; i < pts.size(); i++) {
            BigInteger num = BigInteger.ONE;
            BigInteger den = BigInteger.ONE;
            for (int j = 0; j < pts.size(); j++) {
                if (i == j) continue;
                num = num.multiply(pts.get(j).x.negate());
                den = den.multiply(pts.get(i).x.subtract(pts.get(j).x));
            }
            res = res.add(pts.get(i).y.multiply(num).divide(den));
        }
        return res;
    }
    static int extractSingleInt(String text, String key) {
        int i = text.indexOf(key);
        int s = text.indexOf(":", i) + 1;
        int e = text.indexOf(",", s);
        if (e == -1) e = text.indexOf("}", s);
        return Integer.parseInt(text.substring(s, e).replaceAll("[^0-9]", ""));
    }
    static String extractString(String text, String key) {
        int i = text.indexOf(key);
        int s = text.indexOf("\"", i + key.length()) + 1;
        int e = text.indexOf("\"", s);
        return text.substring(s, e);
    }
}
