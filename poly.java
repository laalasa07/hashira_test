import org.json.JSONObject;
import java.math.BigInteger;
import java.util.*;

public class polyequationvalues{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (line.isEmpty()) break;
            sb.append(line);
        }
        String jsonInput = sb.toString();

        findConstantAndPrintY(jsonInput);
    }

    public static void findConstantAndPrintY(String jsonInput) {
        JSONObject obj = new JSONObject(jsonInput);
        JSONObject keysObj = obj.getJSONObject("keys");
        int k = keysObj.getInt("k"); 
        List<BigInteger> xList = new ArrayList<>();
        List<BigInteger> yList = new ArrayList<>();

        System.out.println("Y values");
        for (String key : obj.keySet()) {
            if (key.equals("keys")) continue;
            JSONObject root = obj.getJSONObject(key);
            int base = Integer.parseInt(root.getString("base"));
            BigInteger y = new BigInteger(root.getString("value"), base);
            xList.add(new BigInteger(key));
            yList.add(y);
            System.out.println(y);
        }
        BigInteger constant = BigInteger.ZERO;
        for (int i = 0; i < k; i++) {
            BigInteger xi = xList.get(i);
            BigInteger yi = yList.get(i);
            BigInteger termNumer = BigInteger.ONE;
            BigInteger termDenom = BigInteger.ONE;

            for (int j = 0; j < k; j++) {
                if (i == j) continue;
                BigInteger xj = xList.get(j);
                termNumer = termNumer.multiply(xj.negate());
                termDenom = termDenom.multiply(xi.subtract(xj));
            }
            constant = constant.add(yi.multiply(termNumer).divide(termDenom));
        }

        System.out.println("c=" + constant);
    }
}
