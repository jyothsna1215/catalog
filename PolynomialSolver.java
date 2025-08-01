import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Paths;
import org.json.JSONArray;
import org.json.JSONObject;

public class PolynomialSolver {
    public static void main(String[] args) throws Exception {
        String content = new String(Files.readAllBytes(Paths.get("input.json")));
        JSONObject input = new JSONObject(content);
        JSONArray testcases = input.getJSONArray("testcases");

        for (int t = 0; t < testcases.length(); t++) {
            JSONObject testCase = testcases.getJSONObject(t);
            JSONObject keys = testCase.getJSONObject("keys");
            int k = keys.getInt("k");

            BigInteger constant = BigInteger.ONE;
            for (int i = 1; i <= k; i++) {
                JSONObject rootObj = testCase.getJSONObject(String.valueOf(i));
                int base = Integer.parseInt(rootObj.getString("base"));
                String value = rootObj.getString("value");
                BigInteger root = new BigInteger(value, base);
                constant = constant.multiply(root.negate());
            }

            System.out.println(constant);
        }
    }
}
