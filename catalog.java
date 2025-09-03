import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigInteger;

public class PolynomialSolver {
    public static void main(String[] args) {
        String jsonString = readJsonFile("input.json");
        if (jsonString == null) {
            System.out.println("Error reading JSON file");
            return;
        }

        try {
            JSONObject jsonObject = new JSONObject(jsonString);

            // Parse roots from keys "1" and "3"
            double r1 = parseRoot(jsonObject, "1");
            double r2 = parseRoot(jsonObject, "3");

            // Get 'a' if present, else default to 1
            double a = jsonObject.has("a") ? jsonObject.getDouble("a") : 1.0;

            double c = a * r1 * r2;

            System.out.println(c);
        } catch (Exception e) {
            System.out.println("Error processing JSON: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Parse root value from JSON key, convert from given base using BigInteger
    private static double parseRoot(JSONObject jsonObject, String key) {
        if (!jsonObject.has(key)) {
            throw new IllegalArgumentException("Key " + key + " not found in JSON");
        }
        JSONObject rootObj = jsonObject.getJSONObject(key);
        String baseStr = rootObj.getString("base");
        String valueStr = rootObj.getString("value");

        int base = Integer.parseInt(baseStr);

        // Use BigInteger for large base conversions
        BigInteger bigIntValue = new BigInteger(valueStr, base);

        // Convert BigInteger to double (approximate for very large values)
        return bigIntValue.doubleValue();
    }

    private static String readJsonFile(String filePath) {
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line);
            }
            return content.toString();
        } catch (IOException e) {
            return null;
        }
    }
}
